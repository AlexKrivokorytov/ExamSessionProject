package ui;

import model.*;
import service.UniversityService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

/**
 * Головне вікно програми.
 */
public class MainFrame extends JFrame {
    private final UniversityService service;
    private final DefaultTableModel studentModel;
    private final DefaultTableModel scheduleModel;
    private final JTextArea debtorArea;

    public MainFrame(UniversityService service) {
        this.service = service;
        setupFrame();
        
        // Панель інструментів
        add(createToolBar(), BorderLayout.NORTH);

        // Вкладки
        JTabbedPane tabs = new JTabbedPane();
        
        // Таблиця студентів
        studentModel = new DefaultTableModel(new String[]{"Group", "ID", "Name", "Has Debt"}, 0);
        tabs.add("Students List", new JScrollPane(new JTable(studentModel)));
        
        // Таблиця дисциплін
        scheduleModel = new DefaultTableModel(new String[]{"Group", "Subject", "Date", "Type"}, 0);
        tabs.add("Session / Subjects", new JScrollPane(new JTable(scheduleModel)));
        
        // Боржники
        debtorArea = new JTextArea();
        debtorArea.setEditable(false);
        tabs.add("Academic Debtors", new JScrollPane(debtorArea));
        
        add(tabs, BorderLayout.CENTER);

        // Підписка на оновлення даних (Observer Pattern)
        service.addListener(this::refreshData);
        
        refreshData();
    }

    private void setupFrame() {
        setTitle("Student Performance Accounting [IDZ]");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private JToolBar createToolBar() {
        JToolBar toolBar = new JToolBar();
        toolBar.setFloatable(false);

        JButton btnAddGroup = new JButton("Add Group");
        btnAddGroup.addActionListener(e -> onAddGroup());
        
        JButton btnAddStudent = new JButton("Add Student");
        btnAddStudent.addActionListener(e -> onAddStudent());
        
        JButton btnAddSubject = new JButton("Add Subject");
        btnAddSubject.addActionListener(e -> onAddSubject());
        
        JButton btnAddGrade = new JButton("Add Grade");
        btnAddGrade.addActionListener(e -> onAddGrade());
        
        JButton btnSave = new JButton("Save All");
        btnSave.addActionListener(e -> service.save());

        toolBar.add(btnAddGroup);
        toolBar.add(btnAddStudent);
        toolBar.add(btnAddSubject);
        toolBar.add(btnAddGrade);
        toolBar.addSeparator();
        toolBar.add(btnSave);

        return toolBar;
    }

    // Обробники подій
    private void onAddGroup() {
        String name = JOptionPane.showInputDialog(this, "Enter group name:");
        if (name != null) {
            try {
                service.addGroup(name);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void onAddStudent() {
        AcademicGroup group = selectGroup();
        if (group != null) {
            String id = JOptionPane.showInputDialog(this, "Student ID:");
            if (id == null) return;
            String name = JOptionPane.showInputDialog(this, "Full Name:");
            if (name == null) return;
            try {
                service.addStudent(group, id, name);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void onAddSubject() {
        AcademicGroup group = selectGroup();
        if (group != null) {
            String name = JOptionPane.showInputDialog(this, "Subject name:");
            if (name == null) return;
            SubjectType type = (SubjectType) JOptionPane.showInputDialog(this, "Control type:", "Select", 
                                JOptionPane.QUESTION_MESSAGE, null, SubjectType.values(), SubjectType.EXAM);
            if (type == null) return;
            try {
                service.addSubject(group, name, type);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void onAddGrade() {
        AcademicGroup group = selectGroup();
        if (group != null && !group.students.isEmpty() && !group.subjects.isEmpty()) {
            Student student = (Student) JOptionPane.showInputDialog(this, "Select student:", "Grade", 
                                JOptionPane.QUESTION_MESSAGE, null, group.students.toArray(), null);
            if (student == null) return;
            Subject subject = (Subject) JOptionPane.showInputDialog(this, "Select subject:", "Grade", 
                                JOptionPane.QUESTION_MESSAGE, null, group.subjects.toArray(), null);
            if (subject == null) return;
            String scoreStr = JOptionPane.showInputDialog(this, "Enter score (0-100):");
            if (scoreStr == null) return;
            try {
                service.addGrade(student, subject, scoreStr);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private AcademicGroup selectGroup() {
        if (service.groups.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Add a group first!");
            return null;
        }
        return (AcademicGroup) JOptionPane.showInputDialog(this, "Select group:", "Groups", 
                JOptionPane.QUESTION_MESSAGE, null, service.groups.toArray(), null);
    }

    /**
     * Оновлення даних в інтерфейсі.
     */
    private void refreshData() {
        studentModel.setRowCount(0);
        scheduleModel.setRowCount(0);
        StringBuilder debtors = new StringBuilder("=== ACADEMIC DEBTORS LIST ===\n\n");

        for (AcademicGroup group : service.groups) {
            for (Student s : group.students) {
                studentModel.addRow(new Object[]{group.name, s.id, s.fullName, s.hasDebts() ? "YES" : "NO"});
            }
            for (Subject sub : group.subjects) {
                scheduleModel.addRow(new Object[]{group.name, sub.name, sub.date, sub.type});
            }
            service.getDebtors(group).forEach(d -> 
                debtors.append(String.format("[%s] %s (ID: %s)\n", group.name, d.fullName, d.id)));
        }
        debtorArea.setText(debtors.toString());
    }
}
