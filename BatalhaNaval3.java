import java.util.Random;
import java.util.Scanner;

public class BatalhaNaval3 {

    public static void batalhaNaval(){
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" ");
        String titulo = """
                                 ,----,                ,--,                                                                                               ,--,    
                               ,/   .`|             ,---.'|           ,--,                                ,--.                                         ,---.'|    
    ,---,.    ,---,          ,`   .'  : ,---,       |   | :         ,--.'|   ,---,                      ,--.'|   ,---,                     ,---,       |   | :    
  ,'  .'  \\  '  .' \\       ;    ;     /'  .' \\      :   : |      ,--,  | :  '  .' \\                 ,--,:  : |  '  .' \\            ,---.  '  .' \\      :   : |    
,---.' .' | /  ;    '.   .'___,/    ,'/  ;    '.    |   ' :   ,---.'|  : ' /  ;    '.            ,`--.'`|  ' : /  ;    '.         /__./| /  ;    '.    |   ' :    
|   |  |: |:  :       \\  |    :     |:  :       \\   ;   ; '   |   | : _' |:  :       \\           |   :  :  | |:  :       \\   ,---.;  ; |:  :       \\   ;   ; '    
:   :  :  /:  |   /\\   \\ ;    |.';  ;:  |   /\\   \\  '   | |__ :   : |.'  |:  |   /\\   \\          :   |   \\ | ::  |   /\\   \\ /___/ \\  | |:  |   /\\   \\  '   | |__  
:   |    ; |  :  ' ;.   :`----'  |  ||  :  ' ;.   : |   | :.'||   ' '  ; :|  :  ' ;.   :         |   : '  '; ||  :  ' ;.   :\\   ;  \\ ' ||  :  ' ;.   : |   | :.'| 
|   :     \\|  |  ;/  \\   \\   '   :  ;|  |  ;/  \\   \\'   :    ;'   |  .'. ||  |  ;/  \\   \\        '   ' ;.    ;|  |  ;/  \\   \\\\   \\  \\: ||  |  ;/  \\   \\'   :    ; 
|   |   . |'  :  | \\  \\ ,'   |   |  ''  :  | \\  \\ ,'|   |  ./ |   | :  | ''  :  | \\  \\ ,'        |   | | \\   |'  :  | \\  \\ ,' ;   \\  ' .'  :  | \\  \\ ,'|   |  ./  
'   :  '; ||  |  '  '--'     '   :  ||  |  '  '--'  ;   : ;   '   : |  : ;|  |  '  '--'          '   : |  ; .'|  |  '  '--'    \\   \\   '|  |  '  '--'  ;   : ;    
|   |  | ; |  :  :           ;   |.' |  :  :        |   ,/    |   | '  ,/ |  :  :                |   | '`--'  |  :  :           \\   `  ;|  :  :        |   ,/     
|   :   /  |  | ,'           '---'   |  | ,'        '---'     ;   : ;--'  |  | ,'                '   : |      |  | ,'            :   \\ ||  | ,'        '---'      
|   | ,'   `--''                     `--''                    |   ,/      `--''                  ;   |.'      `--''               '---" `--''                     
`----'                                                        '---'                              '---'
""";

        System.out.println("\u001B[96m" + titulo + "\u001B[0m");
        System.out.println(" ");
        System.out.println(" ");
    }

    public static void main (String[] args){
        Scanner recebe = new Scanner(System.in);
        Random aleatorio = new Random();
        char[][] oceano = new char[10][10];
        char[][] oceano2 = new char[10][10];
        char[][] gabarito = new char[10][10];
        char[] belonaves = {'S', 'F', 'D'};
        int x, y;
        int[] coordenadas;
        char belonave;
        int totalPartes = 0;
        byte vidas = 5;
        byte quantidadeBombas = 10;
        byte embarcacoesDestruidas = 0;
        boolean desistiu = false;

        for(int i = 0; i<3; i++){
            totalPartes = totalPartes + tamanhoBelonave(belonaves[i]);
        }

        preencherOceano(oceano);
        preencherOceano(oceano2);

        for(int i = 0; i<3; i++){
            colocarBelonave(oceano, aleatorio, belonaves[i]);
        }

        colocarBombas(oceano, aleatorio, quantidadeBombas);

        copiarOceano(oceano, gabarito);

        batalhaNaval();

        System.out.println("OLÁ JOGADOR!");
        System.out.println("VOCÊ DEVE TENTAR DESTRUIR TODAS AS BELONAVES - SÃO 3!!!");
        for(int i = 0; i<3; i++){
            System.out.println(nomeBelonave(belonaves[i]) + " = " + tamanhoBelonave(belonaves[i]) + " PARTES");
        }
        System.out.println("AS BELONAVES PODEM ESTAR DA ESQUERDA PARA A DIREITA OU DE CIMA PARA BAIXO!!!");
        System.out.println("CUIDADO!!! EXISTEM " + quantidadeBombas + " BOMBAS (B) ESCONDIDAS NO OCEANO E VOCÊ TEM APENAS " + vidas + " VIDAS!!!");
        System.out.println("BOA SORTE!!!");
        System.out.println("-----------------------------------------------------------------------------------------------------");

        //jogo começa aqui

        do{
            coordenadas = ataque(recebe);
            x = coordenadas[0];
            if(x == -1){
                desistiu = true;
            }
            else{
                y = coordenadas[1];
                belonave = oceano[x][y];
                switch (belonave) {
                    case '°':
                        System.out.println("VOCÊ NÃO ACERTOU NADA!!!");
                        oceano[x][y] = 'X';
                        oceano2[x][y] = 'A';
                    break;

                    case 'S':
                    case 'F':
                    case 'D':
                        System.out.println("PARABÉNS, VOCÊ ACERTOU UMA PARTE DA BELONAVE " + nomeBelonave(belonave) + "!!! (ela possui " + tamanhoBelonave(belonave) + " partes!!!)");
                        embarcacoesDestruidas++;
                        oceano[x][y] = 'X';
                        oceano2[x][y] = belonave;
                        verificarDestruicao(oceano, belonave);
                    break;

                    case 'B':
                        System.out.println("BOOOM!!! VOCÊ ACERTOU UMA BOMBA E PERDEU 1 VIDA!!!");
                        vidas--;
                        oceano[x][y] = 'X';
                        oceano2[x][y] = 'B';
                    break;

                    default:
                        System.out.println("LOCAL JÁ ATACADO ANTERIORMENTE");
                    break;
                }
                System.out.println(" ");
                mostrarOceano(oceano2);
                System.out.println(" ");
                System.out.println(" ");
                mostrarSituacao(oceano, vidas, belonaves);
            }
        }while(!desistiu && embarcacoesDestruidas != totalPartes && vidas > 0);

        //jogo termina aqui

        System.out.println(" ");
        System.out.println(" ");
        if(embarcacoesDestruidas == totalPartes){
            vitoria();
        }
        else{
            if(desistiu){desistencia();}
            else{derrota();}
        }

        System.out.println(" ");
        System.out.println(" ");
        System.out.println("GABARITO = ");
        mostrarOceano(gabarito);

        recebe.close();
    }

    //função que devolve quantas partes cada belonave possui
    public static int tamanhoBelonave(char belonave){
        int tamanho = 0;
        switch (belonave) {
            case 'S':
                tamanho = 3;
            break;

            case 'F':
                tamanho = 5;
            break;

            case 'D':
                tamanho = 7;
            break;
        }
        return tamanho;
    }

    //função que devolve o nome de cada belonave
    public static String nomeBelonave(char belonave){
        String nome = "";
        switch (belonave) {
            case 'S':
                nome = "SUBMARINO";
            break;

            case 'F':
                nome = "FRAGATA";
            break;

            case 'D':
                nome = "DESTROYER";
            break;
        }
        return nome;
    }

    public static void preencherOceano(char[][] oceano){
        for(int i = 0; i<10; i++){
            for(int j = 0; j<10; j++){
                oceano[i][j] = '°';
            }
        }
    }

    public static void copiarOceano(char[][] origem, char[][] destino){
        for(int i = 0; i<10; i++){
            for(int j = 0; j<10; j++){
                destino[i][j] = origem[i][j];
            }
        }
    }

    //procedimento que sorteia o local e o sentido de uma belonave e coloca ela no oceano
    public static void colocarBelonave(char[][] oceano, Random aleatorio, char belonave){
        int x, y, sentido;
        int tamanho = tamanhoBelonave(belonave);
        byte podeColocar = 0;

        do{
            x = aleatorio.nextInt(0, 10);
            y = aleatorio.nextInt(0, 10);
            sentido = aleatorio.nextInt(1, 3);
            byte vazio = 0;
            switch (sentido) {
                case 1:
                    if(y+tamanho-1 <= 9){
                        for (int k = y; k<=y+tamanho-1; k++){
                            if(oceano[x][k] != '°'){
                                vazio++;
                            }
                        }
                        if(vazio == 0){
                            for(int i = y; i<=y+tamanho-1; i++){
                                oceano[x][i] = belonave;
                            }
                            podeColocar++;
                        }
                    }
                break;

                case 2:
                    if(x+tamanho-1 <= 9){
                        for (int k = x; k<=x+tamanho-1; k++){
                            if(oceano[k][y] != '°'){
                                vazio++;
                            }
                        }
                        if(vazio == 0){
                            for(int i = x; i<=x+tamanho-1; i++){
                                oceano[i][y] = belonave;
                            }
                            podeColocar++;
                        }
                    }
                break;
            }
        }while(podeColocar == 0);
    }

    //procedimento que sorteia os locais das bombas e coloca elas somente em casas vazias
    public static void colocarBombas(char[][] oceano, Random aleatorio, byte quantidade){
        int x, y;
        byte colocadas = 0;

        do{
            x = aleatorio.nextInt(0, 10);
            y = aleatorio.nextInt(0, 10);
            if(oceano[x][y] == '°'){
                oceano[x][y] = 'B';
                colocadas++;
            }
        }while(colocadas < quantidade);
    }

    //função que conta quantas partes de uma belonave ainda não foram atingidas
    public static byte contarPartes(char[][] oceano, char belonave){
        byte partes = 0;
        for(int i = 0; i<10; i++){
            for(int j = 0; j<10; j++){
                if(oceano[i][j] == belonave){
                    partes++;
                }
            }
        }
        return partes;
    }

    public static void verificarDestruicao(char[][] oceano, char belonave){
        if(contarPartes(oceano, belonave) == 0){
            System.out.println(" ");
            System.out.println("ATENÇÃO!!! A BELONAVE " + nomeBelonave(belonave) + " FOI DESTRUÍDA COMPLETAMENTE!!!");
        }
    }

    public static void mostrarOceano(char[][] oceano){
        System.out.print("X 0  1  2  3  4  5  6  7  8  9");
        for(int i = 0; i<10; i++){
            System.out.println(" ");
            System.out.print(i + " ");
            for(int j = 0; j<10; j++){
                System.out.print(oceano[i][j] + "  ");
            }
        }
        System.out.println(" ");
    }

    //procedimento que mostra as vidas e quantas e quais belonaves ainda faltam destruir
    public static void mostrarSituacao(char[][] oceano, byte vidas, char[] belonaves){
        byte faltam = 0;
        String lista = "";

        for(int i = 0; i<3; i++){
            if(contarPartes(oceano, belonaves[i]) > 0){
                if(faltam > 0){
                    lista = lista + ", ";
                }
                lista = lista + nomeBelonave(belonaves[i]);
                faltam++;
            }
        }
        if(faltam == 0){
            lista = "NENHUMA";
        }

        System.out.println("VIDAS RESTANTES = " + vidas);
        System.out.println("BELONAVES QUE FALTAM DESTRUIR = " + faltam + " (" + lista + ")");
        System.out.println(" ");
        System.out.println(" ");
    }

    public static int[] ataque(Scanner recebe){
        int x, y;
        do{
            System.out.println("Digite as coordenadas para ATACAR - Desistência; X = -1: ");
            System.out.print("Coordenada X - LINHA = ");
            x = recebe.nextInt();
            if(x == -1){return new int[]{x};}
            System.out.print("Coordenada Y - COLUNA = ");
            y = recebe.nextInt();
            System.out.println(" ");
            System.out.println(" ");
        }while(x > 9 || x < -1 || y > 9 || y < 0);

        return new int[]{x, y};
    }

    public static void vitoria(){
        String arte = """
▄▄▄ ▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄      ▄▄▄ ▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄
█ █ █ █ █ ▄▄▄ █ █ ▄▄▄▄█ █ ▄▄▄▄█      █ █ █ █ █ ▄▄▄▄█ █ ▀██ █ █ ▄▄▄▄█ █ ▄▄▄▄█ █ █ █ █ █ █
█▄▀█▀▄█ █ █▄█ █ █ █▄▄▄▄ █ ▄▄▄█▄      █▄▀█▀▄█ █ ▄▄▄█▄ █ █▄▀ █ █ █▄▄▄▄ █ ▄▄▄█▄ █ █▄█ █ █▄█
 ▀█▄█▀  █▄▄▄▄▄█ █▄▄▄▄▄█ █▄▄▄▄▄█       ▀█▄█▀  █▄▄▄▄▄█ █▄█▀█▄█ █▄▄▄▄▄█ █▄▄▄▄▄█ █▄▄▄▄▄█ █▄█

▄▄▄▄      ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄      ▄▄▄▄▄▄       ▄▄▄ ▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄
█▄ █      █ ▄▄▄▄█ █ ▄ ▄ █      █▄▄▄▄▀█      █ █ █ █ █ ▄▄▄▄█ █ ▀██ █ █ ▄▄▄▄█ █ ▄▄▄▄█
 █ █      █ ▄▄▄█▄ █ █ █ █      ▄█▄▄▄▀█      █▄▀█▀▄█ █ ▄▄▄█▄ █ █▄▀ █ █ █▄▄▄▄ █ ▄▄▄█▄
 █▄█      █▄▄▄▄▄█ █▄█▀█▄█      █▄▄▄▄█▀       ▀█▄█▀  █▄▄▄▄▄█ █▄█▀█▄█ █▄▄▄▄▄█ █▄▄▄▄▄█
""";

        System.out.println("\u001B[92m" + arte + "\u001B[0m");
    }

    public static void derrota(){
        String arte = """
▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄
█ ▄ ▄ █ █ ▄▄▄ █ █ ▄▄▄ █ █▄▄ ▄▄█ █ ▄▄▄▄█
█ █ █ █ █ █▄█ █ █ ▄ ▄▄█   █ █   █ ▄▄▄█▄
█▄█▀█▄█ █▄▄▄▄▄█ █▄█▄▄▄█   █▄█   █▄▄▄▄▄█
           ▄▄▄▄▄▄  ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄
▄▄▄▄▄      █ ▄▄ ▀█ █ ▄▄▄▄█ █ ▄▄▄ █ █ ▄▄▄ █ █ ▄▄▄ █ █▄▄ ▄▄█ █ ▄▄▄ █
█▄▄▄█      █ █▄▀ █ █ ▄▄▄█▄ █ ▄ ▄▄█ █ ▄ ▄▄█ █ █▄█ █   █ █   █ ▄▄▄ █
           █▄▄▄▄█▀ █▄▄▄▄▄█ █▄█▄▄▄█ █▄█▄▄▄█ █▄▄▄▄▄█   █▄█   █▄█ █▄█
""";

        System.out.println("\u001B[38;2;204;85;0m" + arte + "\u001B[0m");
    }
    public static void desistencia(){
    String arte = """
▄▄▄▄▄▄  ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄ ▄▄▄ ▄▄▄
█ ▄▄ ▀█ █ ▄▄▄▄█ █ ▄▄▄▄█ █▄ ▄█ █ ▄▄▄▄█ █▄▄ ▄▄█ █▄ ▄█ █ █ █ █
█ █▄▀ █ █ ▄▄▄█▄ █▄▄▄▄ █ ▄█ █▄ █▄▄▄▄ █   █ █   ▄█ █▄ █ █▄█ █
█▄▄▄▄█▀ █▄▄▄▄▄█ █▄▄▄▄▄█ █▄▄▄█ █▄▄▄▄▄█   █▄█   █▄▄▄█ █▄▄▄▄▄█

▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄ ▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄      ▄▄▄▄▄ ▄▄▄▄▄▄▄
█ ▄▄▄▄█ █ ▄▄▄ █ █ ▀██ █ █▄▄ ▄▄█ █ ▄▄▄ █ █ ▄▄▄ █      █▄ ▄█ █ ▄▄▄ █
█ █▄▄▄▄ █ █▄█ █ █ █▄▀ █   █ █   █ ▄ ▄▄█ █ ▄▄▄ █      ▄█ █▄ █ ▄▄▄ █
█▄▄▄▄▄█ █▄▄▄▄▄█ █▄█▀█▄█   █▄█   █▄█▄▄▄█ █▄█ █▄█      █▄▄▄█ █▄█ █▄█

▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄ ▄▄▄▄▄▄▄
█ █▀ ▄█ █ █▀ ▄█ █ █▀ ▄█ █ █▀ ▄█ █ █▀ ▄█ █ █▀ ▄█ █ █▀ ▄█ █ █▀ ▄█ █ █▀ ▄█
█ ▄ ▀█▄ █ ▄ ▀█▄ █ ▄ ▀█▄ █ ▄ ▀█▄ █ ▄ ▀█▄ █ ▄ ▀█▄ █ ▄ ▀█▄ █ ▄ ▀█▄ █ ▄ ▀█▄
█▄██▄▄█ █▄██▄▄█ █▄██▄▄█ █▄██▄▄█ █▄██▄▄█ █▄██▄▄█ █▄██▄▄█ █▄██▄▄█ █▄██▄▄█
""";

    System.out.println("\u001B[91m" + arte + "\u001B[0m");
}
}