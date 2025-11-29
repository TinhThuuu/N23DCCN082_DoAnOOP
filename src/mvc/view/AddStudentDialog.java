/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mvc.view;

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
import mvc.model.Person; 
import mvc.model.Student;
import mvc.model.Subject;

public class AddStudentDialog extends JDialog {

    private HomeFrm homeFrm;
    private Subject subject;
    private ArrayList<Student> students;

    private JTextField txtPersonId, txtFullName, txtAddress, txtDob, txtEmail, txtPhone;
    private JTextField txtStudentId, txtClassName, txtYear;
    private JComboBox<String> comboMajor;
    private JButton btnAdd, btnClear, btnCancel;

    public AddStudentDialog(HomeFrm parent, boolean modal) {
        super(parent, modal);
        this.homeFrm = parent;

        setTitle("THÊM MỚI SINH VIÊN");
        setSize(500, 600);
        setLocationRelativeTo(parent);

        initComponents();
        addEventListeners();
    }

    public AddStudentDialog(HomeFrm parent, boolean modal,
            ArrayList<Student> students) {
        this(parent, modal);
        this.students = students;
    }

    private void initComponents() {
        JLabel titleLabel = new JLabel("Thêm mới sinh viên", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLUE);
        this.add(titleLabel, BorderLayout.NORTH);

        //panel trung tam chua 2 panel con
        JPanel centerPanel = new JPanel(new GridLayout(2, 1));
        centerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // panel thong tin ca nhan
        JPanel personalInfoPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        personalInfoPanel.setBorder(new TitledBorder(BorderFactory
                .createEtchedBorder(), "Thông tin cá nhân"));

        personalInfoPanel.add(new JLabel("Số CMND/Căn cước/hộ chiếu:"));
        txtPersonId = new JTextField();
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

        //panel thong tin sinh vien
        JPanel studentInfoPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        studentInfoPanel.setBorder(new TitledBorder(BorderFactory
                .createEtchedBorder(), "Thông tin sinh viên"));

        studentInfoPanel.add(new JLabel("Mã sinh viên:"));
        txtStudentId = new JTextField();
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
        btnAdd = new JButton("Thêm mới");
        btnClear = new JButton("Xóa dữ liệu");
        btnCancel = new JButton("Hủy bỏ");
        bottomPanel.add(btnAdd);
        bottomPanel.add(btnClear);
        bottomPanel.add(btnCancel);
        this.add(bottomPanel, BorderLayout.SOUTH);
    }

    private void addEventListeners() {
        btnCancel.addActionListener(e -> this.dispose());

        btnClear.addActionListener(e -> clearData());

        btnAdd.addActionListener(e -> addStudent());
    }

    private void showMessage(String msg) {
        JOptionPane.showMessageDialog(rootPane, msg);
    }

    private void addStudent() {
        String personId = txtPersonId.getText();
        String fullName = txtFullName.getText();
        String dobStr = txtDob.getText();
        String address = txtAddress.getText();
        String email = txtEmail.getText();
        String phoneNumber = txtPhone.getText();
        String studentId = txtStudentId.getText();
        String studentClass = txtClassName.getText();
        String major = comboMajor.getSelectedItem().toString();
        String schoolYear = txtYear.getText();

        if (personId.isEmpty() || fullName.isEmpty() || dobStr.isEmpty()
                || address.isEmpty() || email.isEmpty()
                || phoneNumber.isEmpty() || studentClass.isEmpty()
                || studentId.isEmpty() || major.isEmpty()
                || schoolYear.isEmpty()) {
            String msg = "Vui lòng nhập thông tin đầy đủ";
            showMessage(msg);
        } else {
            try {
                Student student = new Student(studentId, studentClass,
                        major, schoolYear, personId, address, email,
                        phoneNumber, fullName, dobStr);
                if (students.contains(student)) {
                    String msg = "Sinh viên này đã tồn tại";
                    showMessage(msg);
                } else {
                    homeFrm.addStudentCallback(student);
                    String msg = "Thêm sinh mới thành công";
                    showMessage(msg);
                }
            } catch (InvalidStudentIdException ex) {
                String msg = "Ví dụ: N23DCCN001";
                showMessage(ex.getMessage() + "\n" + msg);
            } catch (InvalidPersonIdException ex) {
                String msg = "ví dụ: 066283882757";
                showMessage(ex.getMessage() + "\n" + msg);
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

    private void clearData() {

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

    }
}
