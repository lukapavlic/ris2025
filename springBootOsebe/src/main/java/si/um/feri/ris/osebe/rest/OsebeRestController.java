package si.um.feri.ris.osebe.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import si.um.feri.ris.osebe.vao.Oseba;
import java.util.ArrayList;
import java.util.List;

@RestController
public class OsebeRestController {

    @GetMapping("osebe")
    public List<Oseba> getAll() {
        List<Oseba> all = new ArrayList<>();
        all.add(new Oseba("","",""));
        all.add(new Oseba("","",""));
        return all;
    }

    @PostMapping("osebe")
    public void add(Oseba o) {
        System.out.println(o);
    }

}
