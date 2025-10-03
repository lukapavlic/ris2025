package si.um.feri.ris.osebe.vao;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Oseba {

    private String ime;
    private String priimek;
    private String email;

    public Oseba(String ime, String priimek, String email) {
        this.ime = ime;
        this.priimek = priimek;
        this.email = email;
    }

}
