package com.student.management.ui;

import com.student.management.model.*;
import com.student.management.service.UniversityService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

/**
 * Головне вікно програми.
 * Модуль 10: Обробка подій та графічний інтерфейс Swing.
 */
public class MainFrame extends JFrame {
    private final UniversityService service;
    private final DefaultTableModel studentModel;
    private final DefaultTableModel scheduleModel;
    private final JTextArea debtorArea;

    public MainFrame(UniversityService service) {
        this.service = service;
        setupFrame();
        
        // Створення панелі інструментів
        add(createToolBar(), BorderLayout.NORTH);

        // Створення вкладок
        JTabbedPane tabs = new JTabbedPane();
        
        // Таблиця студентів
        studentModel = new DefaultTableModel(new String[]{"Group", "ID", "Name", "Has Debt"}, 0);
        tabs.add("Students List", new JScrollPane(new JTable(studentModel)));
        
        // Таблиця розкладу/предметів
        scheduleModel = new DefaultTableModel(new String[]{"Group", "Subject", "Date", "Type"}, 0);
        tabs.add("Session / Subjects", new JScrollPane(new JTable(scheduleModel)));
        
        // Список боржників
        debtorArea = new JTextArea();
        debtorArea.setEditable(false);
        tabs.add("Academic Debtors", new JScrollPane(debtorArea));
        
        add(tabs, BorderLayout.CENTER);

        // Підписка на події зміни даних (Observer Pattern)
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

    // Обробники кнопок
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
            String name = JOptionPane.showInputDialog(this, "Full Name:");
            if (id != null && name != null) {
                group.students.add(new Student(id, name));
                service.save();
            }
        }
    }

    private void onAddSubject() {
        AcademicGroup group = selectGroup();
        if (group != null) {
            String name = JOptionPane.showInputDialog(this, "Subject name:");
            SubjectType type = (SubjectType) JOptionPane.showInputDialog(this, "Control type:", "Select", 
                                JOptionPane.QUESTION_MESSAGE, null, SubjectType.values(), SubjectType.EXAM);
            if (name != null && type != null) {
                group.subjects.add(new Subject(name, LocalDate.now(), type));
                service.save();
            }
        }
    }

    private void onAddGrade() {
        AcademicGroup group = selectGroup();
        if (group != null && !group.students.isEmpty() && !group.subjects.isEmpty()) {
            Student student = (Student) JOptionPane.showInputDialog(this, "Select student:", "Grade", 
                                JOptionPane.QUESTION_MESSAGE, null, group.students.toArray(), null);
            Subject subject = (Subject) JOptionPane.showInputDialog(this, "Select subject:", "Grade", 
                                JOptionPane.QUESTION_MESSAGE, null, group.subjects.toArray(), null);
            String scoreStr = JOptionPane.showInputDialog(this, "Enter score (0-100):");
            
            if (student != null && subject != null && scoreStr != null) {
                student.grades.add(new Grade(subject, Integer.parseInt(scoreStr)));
                service.save();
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
     * Метод оновлення всіх компонентів інтерфейсу при зміні даних.
     */
    private void refreshData() {
        studentModel.setRowCount(0);
        scheduleModel.setRowCount(0);
        StringBuilder debtors = new StringBuilder("=== ACADEMIC DEBTORS LIST ===\n\n");

        for (AcademicGroup group : service.groups) {
            // Заповнення таблиці студентів
            for (Student s : group.students) {
                studentModel.addRow(new Object[]{group.name, s.id, s.fullName, s.hasDebts() ? "YES" : "NO"});
            }
            // Заповнення таблиці предметів
            for (Subject sub : group.subjects) {
                scheduleModel.addRow(new Object[]{group.name, sub.name, sub.date, sub.type});
            }
            // Формування списку боржників
            service.getDebtors(group).forEach(d -> 
                debtors.append(String.format("[%s] %s (ID: %s)\n", group.name, d.fullName, d.id)));
        }
        debtorArea.setText(debtors.toString());
    }
}
