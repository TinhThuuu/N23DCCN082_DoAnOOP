package mvc.controller;

import java.util.ArrayList;
import mvc.exception.InvalidDateOfBirthException;
import mvc.exception.InvalidEmailException;
import mvc.exception.InvalidNameException;
import mvc.exception.InvalidPersonIdException;
import mvc.exception.InvalidPhoneNumberException;
import mvc.exception.InvalidStudentIdException;
import mvc.model.Registering;

/**
 *
 * @author hoang
 */
public interface InforFilter {

    boolean isStudentIdValid(String id) throws InvalidStudentIdException;

    boolean isPersonIdValid(String id) throws InvalidPersonIdException;

    boolean isNameValid(String name) throws InvalidNameException;

    boolean isEmailValid(String email) throws InvalidEmailException;

    boolean isPhoneNumberValid(String phoneNumber) 
            throws InvalidPhoneNumberException;

    boolean isDateOfBirthValid(String dobString) 
            throws InvalidDateOfBirthException;
    
    boolean isRecordExist(ArrayList<Registering> registerings, Registering r);
}
