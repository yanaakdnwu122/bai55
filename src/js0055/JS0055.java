package js0055;

import constant.Message;
import controller.DoctorController;
import dto.DoctorDTO;
import java.util.Scanner;
import utils.Validation;

public class JS0055 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DoctorController controller = new DoctorController();

        while (true) {
            System.out.println(Message.MENU);

            int choice = -1;
            do {
                System.out.print(Message.INPUT_OPTION);
                try {
                    choice = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number!");
                }
            } while (!Validation.isValidInt(choice, 1, 5));

            switch (choice) {
                case 1:
                    DoctorDTO dto = new DoctorDTO();

                    // Input Code
                    String code;
                    do {
                        System.out.print(Message.INPUT_CODE);
                        code = sc.nextLine().trim();
                    } while (!Validation.isValidString(code));
                    dto.setCode(code);

                    // Input Name
                    String name;
                    do {
                        System.out.print(Message.INPUT_NAME);
                        name = sc.nextLine().trim();
                    } while (!Validation.isValidString(name));
                    dto.setName(name);

                    // Input specialization
                    String specialization;
                    do {
                        System.out.print(Message.INPUT_SPECIALIZATION);
                        specialization = sc.nextLine().trim();
                    } while (!Validation.isValidString(specialization));
                    dto.setSpecialization(specialization);

                    // Input Task Type ID
                    int available;
                    while (true) {
                        try {
                            System.out.print(Message.INPUT_AVAILABILITY);
                            available = Integer.parseInt(sc.nextLine().trim());
                            if (Validation.isValidAvailability(available, 0)) {
                                break;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid number!");
                        }
                    }
                    dto.setAvailability(available);
                    // Gọi controller
                    controller.addDoctor(dto);
                    break;

                case 2:

                    String input;
                    while (true) {
                        System.out.print(Message.INPUT_CODE);
                        input = sc.nextLine().trim();

                        if (!Validation.isValidString(input)) {
                            System.out.println("Code must not be empty.");
                            continue;
                        }

                        if (controller.checkCode(input) == null) {
                            System.out.println("Doctor code not found. Please try again.");
                            continue;
                        }
                        break;
                    }

                    String rename;
                    do {
                        System.out.print(Message.INPUT_NAME);
                        rename = sc.nextLine().trim();
                    } while (!Validation.isValidString(rename));

                    // Input specialization
                    String respecialization;
                    do {
                        System.out.print(Message.INPUT_SPECIALIZATION);
                        respecialization = sc.nextLine().trim();
                    } while (!Validation.isValidString(respecialization));

                    // Input Task Type ID
                    int reavailable;
                    while (true) {
                        try {
                            System.out.print(Message.INPUT_AVAILABILITY);
                            reavailable = Integer.parseInt(sc.nextLine().trim());
                            if (Validation.isValidAvailability(reavailable, 0)) {
                                break;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid number!");
                        }
                    }
                    DoctorDTO doc = new DoctorDTO(input, rename, respecialization, reavailable);
                    boolean updated = controller.updateDoctor(doc);
                    if (updated) {
                        System.out.println(Message.UPDATED);
                    } else {
                        System.out.println(Message.UPDATE_FAIL);
                    }
                    break;

                case 3:
                    String id;
                    while (true) {
                        System.out.print(Message.INPUT_CODE);
                        id = sc.nextLine().trim();

                        if (!Validation.isValidString(id)) {
                            System.out.println("Code must not be empty.");
                            continue;
                        }

                        if (controller.checkCode(id) == null) {
                            System.out.println("Doctor code not found. Please try again.");
                            continue;
                        }
                        break;
                    }

                    boolean deleted = controller.delete(id);
                    if (deleted) {
                        System.out.println(Message.DELETE);
                    } else {
                        System.out.println(Message.DELETE_FAIL);
                    }
                    break;

                case 4:
                    String text;
                    do {
                        System.out.println(Message.INPUT_TEXT);
                        text = sc.nextLine().trim();
                    } while (!Validation.isValidString(text));

                    controller.display(text);
                    break;
                case 5:
                    return;
            }
        }
    }

}
