import java.util.Scanner;

public class CalculadoraSubrede {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("-----Calculadora de Sub-redes IPv4-----");

        System.out.println("Digite o prefixo da rede (CIDR, ex: 24 para /24): ");
        int cidr = scanner.nextInt();

        //Validação
        if (cidr < 0 || cidr > 32) {
            System.out.println("Prefixo inválido, use um valor entre 0 e 32.");
            return;
        }

        //Calculadora
        int mascara = 0xffffffff << (32 - cidr);


        int hostsValidos = (int) Math.pow(2, 32 - cidr) - 2;
        if (cidr == 31 || cidr == 32) {
            hostsValidos = 0;
        }


        System.out.println("Prefixo CIDR: /" + cidr);
        System.out.println("Máscara de Sub-rede: " + formatarIP(mascara));
        System.out.println("Total de Hosts Válidos: " + hostsValidos);

        scanner.close();
    }

    //Formatação
    private static String formatarIP(int ip) {
        return String.format("%d.%d.%d.%d",
                (ip >> 24) & 0xff,
                (ip >> 16) & 0xff,
                (ip >> 8) & 0xff,
                (ip) & 0xff);
    }
}
