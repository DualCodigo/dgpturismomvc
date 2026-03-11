package com.dgp.turismomvc.service;

import com.dgp.turismomvc.domain.Distrito;
import com.dgp.turismomvc.exception.NotFoundException;
import com.dgp.turismomvc.repository.DistritoRepository;
import com.dgp.turismomvc.web.dto.DistritoForm;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

/**
 * Servicio: consultas, CRUD y conversiones form<->entidad.
 */
@Service
public class DistritoService {

    private final DistritoRepository repo;

    public DistritoService(DistritoRepository repo) {
        this.repo = repo;
    }

    public List<Distrito> listAll() {
        return repo.findAllByOrderByDistritoNAsc();
    }

    public Distrito getByDistritoNOrThrow(int distritoN) {
        return repo.findByDistritoN(distritoN)
                .orElseThrow(() -> new NotFoundException("No existe el distrito #" + distritoN));
    }

    public Distrito getByIdOrThrow(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("No existe el distrito con id " + id));
    }

    public Distrito createFromForm(DistritoForm form) throws DuplicateKeyException {
        Distrito d = new Distrito();
        applyFormToEntityForCreate(form, d);
        return repo.save(d);
    }

    public Distrito updateFromForm(String id, DistritoForm form) {
        Distrito existing = getByIdOrThrow(id);
        Integer stableDistritoN = existing.getDistritoN();

        applyFormToEntityForUpdate(form, existing);
        existing.setDistritoN(stableDistritoN);

        return repo.save(existing);
    }

    public void deleteById(String id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("No existe el distrito con id " + id);
        }
        repo.deleteById(id);
    }

    public DistritoForm toForm(Distrito d) {
        DistritoForm f = new DistritoForm();
        f.setDistritoN(d.getDistritoN());
        f.setNombre(nvl(d.getNombre()));
        f.setProvincia(nvl(d.getProvincia()));
        f.setCodigoPostal(nvl(d.getCodigoPostal()));
        f.setPoblacion(d.getPoblacion() == null ? 0 : d.getPoblacion());
        f.setDescripcion(nvl(d.getDescripcion()));

        f.setBusParadasClaveText(joinLines(d.getBusParadasClave()));
        f.setColegiosText(joinLines(d.getColegios()));
        f.setCentrosComercialesText(joinLines(d.getCentrosComerciales()));
        f.setMonumentosText(joinLines(d.getMonumentos()));
        f.setPlayasText(joinLines(d.getPlayas()));
        f.setRestaurantesDestacadosText(joinLines(d.getRestaurantesDestacados()));
        f.setHotelesText(joinLines(d.getHoteles()));

        return f;
    }

    private void applyFormToEntityForCreate(DistritoForm f, Distrito d) {
        d.setDistritoN(f.getDistritoN());
        applyFormToEntityForUpdate(f, d);
    }

    private void applyFormToEntityForUpdate(DistritoForm f, Distrito d) {
        d.setNombre(f.getNombre());
        d.setProvincia(f.getProvincia());
        d.setCodigoPostal(f.getCodigoPostal());
        d.setPoblacion(f.getPoblacion());
        d.setDescripcion(f.getDescripcion());

        d.setBusParadasClave(parseLines(f.getBusParadasClaveText()));
        d.setColegios(parseLines(f.getColegiosText()));
        d.setCentrosComerciales(parseLines(f.getCentrosComercialesText()));
        d.setMonumentos(parseLines(f.getMonumentosText()));
        d.setPlayas(parseLines(f.getPlayasText()));
        d.setRestaurantesDestacados(parseLines(f.getRestaurantesDestacadosText()));
        d.setHoteles(parseLines(f.getHotelesText()));
    }

    public static List<String> parseLines(String text) {
        if (text == null) return List.of();
        return Arrays.stream(text.split("\\R"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

    public static String joinLines(List<String> list) {
        if (list == null || list.isEmpty()) return "";
        return String.join("\n", list);
    }

    private static String nvl(String s) {
        return s == null ? "" : s;
    }
}
