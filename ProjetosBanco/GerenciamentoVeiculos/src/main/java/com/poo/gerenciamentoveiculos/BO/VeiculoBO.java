package com.poo.gerenciamentoveiculos.BO;

import com.poo.gerenciamentoveiculos.Dao.VeiculoDAO;
import com.poo.gerenciamentoveiculos.models.Veiculo;
import java.util.List;

public class VeiculoBO {

    VeiculoDAO pDAO;

    public VeiculoBO() {
        pDAO = new VeiculoDAO();
    }

    private boolean validarPlaca(String placa) {
        if (placa == null || placa.isBlank()) return false;

        String formatoAntigo   = "[A-Z]{3}-\\d{4}";
        String formatoMercosul = "[A-Z]{3}\\d[A-Z]\\d{2}";

        return placa.matches(formatoAntigo) || placa.matches(formatoMercosul);
    }

    public Veiculo salvar(Veiculo v) {
        if (!validarPlaca(v.getPlaca())) {
            throw new IllegalArgumentException(
                "Placa inválida: \"" + v.getPlaca() + "\". " +
                "Use o formato antigo (ABC-1234) ou Mercosul (ABC1D23)."
            );
        }
        return pDAO.salvar(v);
    }

    public List<Veiculo> getVeiculos() {
        return pDAO.getVeiculos();
    }

    public Veiculo buscarVeiculoPlaca(String placa) {
        if (!validarPlaca(placa)) {
            throw new IllegalArgumentException(
                "Placa inválida: \"" + placa + "\". " +
                "Use o formato antigo (ABC-1234) ou Mercosul (ABC1D23)."
            );
        }
        return pDAO.buscarVeiculoPlaca(placa);
    }
}