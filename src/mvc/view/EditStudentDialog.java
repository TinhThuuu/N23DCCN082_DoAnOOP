/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mvc.view;

/**
 *
 * @author hoang
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author hoang
 */
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import mvc.exception.InvalidDateOfBirthException;
import mvc.exception.InvalidEmailException;
import mvc.exception.InvalidNameException;
import mvc.exception.InvalidPersonIdException;
import mvc.exception.InvalidPhoneNumberException;
import mvc.exception.InvalidStudentIdException;
import mvc.model.Person; 
import mvc.model.Student;
import mvc.model.Subject;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import mvc.exception.InvalidDateOfBirthException;
import mvc.exception.InvalidEmailException;
import mvc.exception.InvalidNameException;
import mvc.exception.InvalidPersonIdException;
import mvc.exception.InvalidPhoneNumberException;
import mvc.exception.InvalidStudentIdException;
import mvc.model.Student;
import mvc.model.Subject;

public class EditStudentDialog extends JDialog {

    private HomeFrm homeFrm;
    private Student student;

    private JTextField txtPersonId, txtFullName, txtAddress, txtDob, txtEmail, txtPhone;
    private JTextField txtStudentId, txtClassName, txtYear;
    private JComboBox<String> comboMajor;
    private JButton btnUpdate, btnClear, btnCancel;

    public EditStudentDialog(HomeFrm parent, boolean modal) {
        super(parent, modal);
        this.homeFrm = parent;

        setTitle("CHỈNH SỬA THÔNG TIN SINH VIÊN");
        setSize(500, 600);
        setLocationRelativeTo(parent);

        initComponents();
        addEventListeners();

    }

    public EditStudentDialog(HomeFrm parent, boolean modal, Student student) {
        this(parent, modal);
        this.student = student;
        setData();

    }

    private void initComponents() {
        JLabel titleLabel = new JLabel("Chỉnh sửa thông tin sinh viên",
                JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLUE);
        this.add(titleLabel, BorderLayout.NORTH);

        // panel trung tam
        JPanel centerPanel = new JPanel(new GridLayout(2, 1));
        centerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // panel thong tin ca nhan
        JPanel personalInfoPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        personalInfoPanel.setBorder(new TitledBorder(BorderFactory
                .createEtchedBorder(), "Thông tin cá nhân"));

        personalInfoPanel.add(new JLabel("Số CMND/Căn cước/hộ chiếu:"));
        txtPersonId = new JTextField();
        txtPersonId.setEditable(false);
        personalInfoPanel.add(txtPersonId);

        personalInfoPanel.add(new JLabel("Họ và tên:"));
        txtFullName = new JTextField();
        personalInfoPanel.add(txtFullName);

        personalInfoPanel.add(new JLabel("Địa chỉ:"));
        txtAddress = new JTextField();
        personalInfoPanel.add(txtAddress);

        personalInfoPanel.add(new JLabel("Ngày sinh (dd/MM/yyyy):"));
        txtDob = new JTextField();
        personalInfoPanel.add(txtDob);

        personalInfoPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        personalInfoPanel.add(txtEmail);

        personalInfoPanel.add(new JLabel("Số ĐT:"));
        txtPhone = new JTextField();
        personalInfoPanel.add(txtPhone);

        // panel thong tin sinh vien
        JPanel studentInfoPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        studentInfoPanel.setBorder(new TitledBorder(BorderFactory
                .createEtchedBorder(), "Thông tin sinh viên"));

        studentInfoPanel.add(new JLabel("Mã sinh viên:"));
        txtStudentId = new JTextField();
        txtStudentId.setEditable(false);
        studentInfoPanel.add(txtStudentId);

        studentInfoPanel.add(new JLabel("Lớp:"));
        txtClassName = new JTextField();
        studentInfoPanel.add(txtClassName);

        studentInfoPanel.add(new JLabel("Chuyên ngành:"));
        String[] majors = {"Công nghệ thông tin", "Điện tử", "Viễn thông",
            "Quản trị kinh doanh", "Khoa học dữ liệu"};
        comboMajor = new JComboBox<>(majors);
        studentInfoPanel.add(comboMajor);

        studentInfoPanel.add(new JLabel("Niên khóa:"));
        txtYear = new JTextField();
        studentInfoPanel.add(txtYear);

        centerPanel.add(personalInfoPanel);
        centerPanel.add(studentInfoPanel);
        this.add(centerPanel, BorderLayout.CENTER);

        // panel duoi
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        btnUpdate = new JButton("Cập nhật");
        btnClear = new JButton("Xóa dữ liệu");
        btnCancel = new JButton("Hủy bỏ");
        bottomPanel.add(btnUpdate);
        bottomPanel.add(btnClear);
        bottomPanel.add(btnCancel);
        this.add(bottomPanel, BorderLayout.SOUTH);
    }

    private void addEventListeners() {
        btnCancel.addActionListener(e -> this.dispose());

        btnClear.addActionListener(e -> {
            // Xóa toàn bộ dữ liệu trên form
            txtPersonId.setText("");
            txtFullName.setText("");
            txtAddress.setText("");
            txtDob.setText("");
            txtEmail.setText("");
            txtPhone.setText("");
            txtStudentId.setText("");
            txtClassName.setText("");
            txtYear.setText("");
            comboMajor.setSelectedIndex(0);
        });

        btnUpdate.addActionListener(e -> updateData());
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(rootPane, msg);
    }

    private void setData() {
        String format = "dd/MM/yyyy";
        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        txtPersonId.setText(student.getId());
        txtFullName.setText(student.getFullName());
        txtAddress.setText(student.getAddress());
        txtDob.setText(dateFormat.format(student.getDob()));
        txtEmail.setText(student.getEmail());
        txtPhone.setText(student.getPhoneNumber());
        txtStudentId.setText(student.getStudentId());
        txtClassName.setText(student.getStudentClass());
        txtYear.setText(student.getSchoolYear());
//        var comboModel = comboMajor.getModel();
        comboMajor.setSelectedIndex(0);

        for (int i = 0; i < comboMajor.getItemCount(); i++) {
            if (student.getMajor()
                    .compareTo(comboMajor.getItemAt(i).toString()) == 0) {
                comboMajor.setSelectedIndex(i);
                break;
            }
        }
    }

    private void updateData() {

        String fullName = txtFullName.getText();
        String dobStr = txtDob.getText();
        String address = txtAddress.getText();
        String email = txtEmail.getText();
        String phoneNumber = txtPhone.getText();
        String studentClass = txtClassName.getText();
        String major = comboMajor.getSelectedItem().toString();
        String schoolYear = txtYear.getText();

        if (fullName.isEmpty() || dobStr.isEmpty()
                || address.isEmpty() || email.isEmpty()
                || phoneNumber.isEmpty() || studentClass.isEmpty()
                || major.isEmpty()
                || schoolYear.isEmpty()) {
            String msg = "Vui lòng nhập thông tin đầy đủ";
            showMessage(msg);
        } else {
            try {
                student.setFullName(fullName);
                student.setAddress(address);
                student.setDob(dobStr);
                student.setEmail(email);
                student.setPhoneNumber(phoneNumber);
                student.setStudentClass(studentClass);
                student.setMajor(major);
                student.setSchoolYear(schoolYear);
                homeFrm.editStudentCallback(student);
                var msg = "Cập nhật thông tin sinh viên thành công!";
                showMessage(msg);
                dispose();

            } catch (InvalidEmailException ex) {
                String msg = "Ví dụ: exam@gmail.com";
                showMessage(ex.getMessage() + "\n" + msg);
            } catch (InvalidPhoneNumberException ex) {
                String msg = "Ví dụ: 0329077087";
                showMessage(ex.getMessage() + "\n" + msg);
            } catch (InvalidNameException ex) {
                String msg = "Họ tên chỉ chứa chữ cái và dấu cách";
                showMessage(ex.getMessage() + "\n" + msg);
            } catch (InvalidDateOfBirthException ex) {
                String msg = "Ví dụ: 1/1/2001";
                showMessage(ex.getMessage() + "\n" + msg);
            }
        }

    }
}
