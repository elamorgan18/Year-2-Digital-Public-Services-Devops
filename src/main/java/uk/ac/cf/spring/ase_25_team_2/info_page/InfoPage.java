package uk.ac.cf.spring.ase_25_team_2.info_page;


import lombok.Data;

@Data
public class InfoPage {

    private String name;

    private String email;

    private String phoneNumber;

    public InfoPage(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

}
