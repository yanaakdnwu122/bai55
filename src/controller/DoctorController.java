package controller;

import dto.DoctorDTO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import model.Doctor;
import view.DoctorView;

public class DoctorController {

    private final List<Doctor> doctor = new ArrayList<>();
    private DoctorView view = new DoctorView();

    public void addDoctor(DoctorDTO dto) {
        Doctor doc = new Doctor(dto.getCode(),
                dto.getName(),
                dto.getSpecialization(),
                dto.getAvailability());
        doctor.add(doc);
    }

    public Doctor checkCode(String code) {
        for (Doctor doc : doctor) {
            if (doc.getCode().equalsIgnoreCase(code)) {
                return doc;
            }
        }
        return null;
    }

    public boolean updateDoctor(DoctorDTO dto) {
        Doctor doc = checkCode(dto.getCode());
        if (doc == null) {
            return false;
        }
        doc.setName(dto.getName());
        doc.setSpecialization(dto.getSpecialization());
        doc.setAvailability(dto.getAvailability());
        return true;
    }

    public boolean delete(String code) {
    Iterator<Doctor> iterator = doctor.iterator();
    while (iterator.hasNext()) {
        Doctor doc = iterator.next();
        if (doc.getCode().equalsIgnoreCase(code)) {
            iterator.remove();
            return true;
        }
    }
    return false;
}


    public void display(String keyword) {
        StringBuilder sb = new StringBuilder();
        for (Doctor doc : doctor) {
            if (doc.getName().toLowerCase().contains(keyword.toLowerCase())
                    || doc.getSpecialization().toLowerCase().contains(keyword.toLowerCase())) {
                sb.append(doc.toString()).append("\n");
            }
        }
        view.displayDoctorTable(sb.toString());
    }
}
