package si.um.feri.ris.osebe.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoRestController {

    @GetMapping("info")
    public String info() {
        return "Info";
    }
}
