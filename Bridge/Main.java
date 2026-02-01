

public class Main {
    public static void main(String[] args) {

        Formato pdf = new PDF();
        Formato html = new HTML();

        Relatorio financeiroPDF = new RelatorioFinanceiro(pdf);
        Relatorio tecnicoHTML = new RelatorioTecnico(html);

        financeiroPDF.gerar();
        tecnicoHTML.gerar();
        
    }


}