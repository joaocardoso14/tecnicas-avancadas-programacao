package Model;

public class Veterinario extends Pessoa{
    private String espe; // Especialização
    private String crmv; //registro profissional do médico-veterinário

    public String getEspe() {
        return espe;
    }

    public void setEspe(String espe) {
        this.espe = espe;
    }

    public String getCrmv() {
        return crmv;
    }

    public void setCrmv(String crmv) {
        this.crmv = crmv;
    }
    
}
