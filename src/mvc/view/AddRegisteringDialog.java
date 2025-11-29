/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mvc.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import mvc.controller.InforFilterImp;
import mvc.model.Registering;
import mvc.model.Student;
import mvc.model.Subject;

/**
 *
 * @author hoang
 */
public class AddRegisteringDialog extends JDialog {

    private Subject subject;
    private Student student;
    private HomeFrm homeFrm;

    private ArrayList<Student> students;
    private ArrayList<Subject> subjects;
    private ArrayList<Registering> registerings;

    private JTextField txtStudentIdInput, txtSubjectIdInput;
    private JTextField txtStudentIdInfo, txtFullNameInfo, txtMajorInfo,
            txtSubjectIdInfo, txtSubjectNameInfo, txtRegisterTimeInfo;
    private JButton btnSearchStudent, btnSearchSubject;
    private JButton btnRegister, btnClear, btnCancel;

    public AddRegisteringDialog(HomeFrm parent, boolean modal) {
        super(parent, modal);
        this.homeFrm = parent;

        setTitle("ĐĂNG KÝ MÔN HỌC");
        setSize(550, 500);
        setLocationRelativeTo(parent);

        initComponents();
        addEventListeners();
    }

    public AddRegisteringDialog(HomeFrm parent, boolean modal,
            ArrayList<Student> students, ArrayList<Subject> subjects,
            ArrayList<Registering> registerings) {
        this(parent, modal);
        this.students = students;
        this.subjects = subjects;
        this.registerings = registerings;
    }

    private void initComponents() {
        JLabel titleLabel = new JLabel("Đăng ký môn học", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLUE);
        add(titleLabel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 10));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        inputPanel.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(), "Thông tin nhập liệu"));

        JPanel studentIdRowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        studentIdRowPanel.add(new JLabel("Mã sinh viên:"));
        txtStudentIdInput = new JTextField(20); // Đặt kích thước ưu tiên
        studentIdRowPanel.add(txtStudentIdInput);
        btnSearchStudent = new JButton("Tìm sinh viên");
        studentIdRowPanel.add(btnSearchStudent);

        JPanel subjectIdRowPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        subjectIdRowPanel.add(new JLabel("Mã môn học:"));
        txtSubjectIdInput = new JTextField(20); // Đặt kích thước ưu tiên
        subjectIdRowPanel.add(txtSubjectIdInput);
        btnSearchSubject = new JButton("Tìm môn học");
        subjectIdRowPanel.add(btnSearchSubject);

        inputPanel.add(studentIdRowPanel);
        inputPanel.add(subjectIdRowPanel);

        JPanel infoPanel = new JPanel(new GridLayout(6, 2, 5, 10));
        infoPanel.setBorder(new TitledBorder(BorderFactory.createEtchedBorder(), "Thông tin đăng ký"));

        txtStudentIdInfo = new JTextField();
        txtStudentIdInfo.setEditable(false);
        txtFullNameInfo = new JTextField();
        txtFullNameInfo.setEditable(false);
        txtMajorInfo = new JTextField();
        txtMajorInfo.setEditable(false);
        txtSubjectIdInfo = new JTextField();
        txtSubjectIdInfo.setEditable(false);
        txtSubjectNameInfo = new JTextField();
        txtSubjectNameInfo.setEditable(false);
        txtRegisterTimeInfo = new JTextField();
        txtRegisterTimeInfo.setEditable(false);
        infoPanel.add(new JLabel("Mã sinh viên:"));
        infoPanel.add(txtStudentIdInfo);
        infoPanel.add(new JLabel("Họ và tên:"));
        infoPanel.add(txtFullNameInfo);
        infoPanel.add(new JLabel("Ngành:"));
        infoPanel.add(txtMajorInfo);
        infoPanel.add(new JLabel("Mã môn học:"));
        infoPanel.add(txtSubjectIdInfo);
        infoPanel.add(new JLabel("Tên môn học:"));
        infoPanel.add(txtSubjectNameInfo);
        infoPanel.add(new JLabel("Thời gian đăng ký:"));
        infoPanel.add(txtRegisterTimeInfo);

        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(infoPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnRegister = new JButton("Đăng ký");
        btnClear = new JButton("Xóa dữ liệu");
        btnCancel = new JButton("Hủy bỏ");
        bottomPanel.add(btnRegister);
        bottomPanel.add(btnClear);
        bottomPanel.add(btnCancel);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void addEventListeners() {
        btnCancel.addActionListener(e -> this.dispose());

        btnClear.addActionListener(e -> clearInputs());

        btnRegister.addActionListener(e -> addNewRegister());
        btnSearchStudent.addActionListener(e -> searchStudent());
        btnSearchSubject.addActionListener(e -> searchSubject());
    }

    // Phương thức dọn dẹp các ô nhập liệu
    private void clearInputs() {
        txtStudentIdInput.setText("");
        txtSubjectIdInput.setText("");
        txtStudentIdInfo.setText("");
        txtFullNameInfo.setText("");
        txtMajorInfo.setText("");
        txtSubjectIdInfo.setText("");
        txtSubjectNameInfo.setText("");
        txtRegisterTimeInfo.setText("");
    }

    private void addNewRegister() {
        if (student == null || subject == null) {
            var msg = "Vui lòng nhập vào mã sinh viên và mã môn học trước!";
            showMessage(msg);
        } else {
            var currentTime = new Date();
            var format = "dd/MM/yyyy HH:mm:ss";
            var dateFormat = new SimpleDateFormat(format);
            txtRegisterTimeInfo.setText(dateFormat.format(currentTime));
            var checker = new InforFilterImp();

            Registering r = new Registering(student, subject, currentTime);
            if (checker.isRecordExist(registerings, r)) {
                var msg = "Sinh viên " + student.getFullName() + " đã "
                        + "đăng ký môn học " + subject.getName() + " trước đó.";
                showMessage(msg);
            } else {
                String msg = "";
                homeFrm.addRegisteringCallback(r) ;
                msg = "Đăng ký môn học thành công!";

//                msg = "Đăng ký môn học thất bại! "
//                        + "Số môn học được phép đăng ký không quá 7.";

                showMessage(msg);
                dispose();
            }

        }
    }

    private void searchStudent() {
        student = null;
        String studentId = txtStudentIdInput.getText().trim().toUpperCase();
        if (studentId.isEmpty()) {
            String msg = "Vui lòng nhập mã sinh viên cần tìm";
            showMessage(msg);
        } else {
            for (Student s : students) {
                if (s.getStudentId().compareTo(studentId) == 0) {
                    student = s;
                    break;
                }
            }
            if (student != null) {
                txtStudentIdInfo.setText(student.getStudentId());
                txtFullNameInfo.setText(student.getFullName());
                txtMajorInfo.setText(student.getMajor());
            } else {
                txtStudentIdInfo.setText("");
                txtFullNameInfo.setText("");
                txtMajorInfo.setText("");
                var msg = "Sinh viên cần tìm không tồn tại. Vui lòng thử lại!";
                showMessage(msg);
            }
        }
    }

    private void searchSubject() {
        subject = null;
        String subjectIdStr = txtSubjectIdInput.getText();
        if (subjectIdStr.isEmpty()) {
            var msg = "Vui lòng nhập mã sinh viên cần tìm!";
            showMessage(msg);
        } else { // tìm kiếm môn học trong ds sv
            int subjectId = Integer.parseInt(subjectIdStr);
            for (Subject s : subjects) {
                if (s.getId() == subjectId) {
                    subject = s;
                    break;
                }
            }
            if (subject != null) {
                txtSubjectNameInfo.setText(subject.getName());
                txtSubjectIdInfo.setText(subject.getId() + "");
            } else {
                txtSubjectNameInfo.setText("");
                txtSubjectIdInfo.setText("");
                var msg = "Môn học cần tìm không tồn tại. Vui lòng thử lại!";
                showMessage(msg);
            }
        }
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(rootPane, msg);
    }
}
