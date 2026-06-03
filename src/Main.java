void main() {
    Scanner sc = new Scanner(System.in);

    double maior=0,menor=999999999;
    double media=0,soma=0;

    double[] temp = new double[10];

    // Pega 10 dados do teclado e guarda no temp
    for (int i = 0; i<10; i++) {
        System.out.println("Informe as temperaturas de Marte (N°"+(i+1)+")");
        temp[i]= sc.nextDouble();
    }
    // Organiza o Vetor em ordem crescente
    Arrays.sort(temp);

    // Desafio Extra (not 67)
    System.out.println("\n--------------- Desafio ---------------");
    for (int d = temp.length-1; d > 0; d--){
        System.out.println(temp[d]);
    }
    System.out.println("--------------- Desafio ---------------\n");

    // Maior e menor temperatura
    for (int a=0; a < temp.length;a++){

        if (temp[a]>maior){
            maior = temp[a];
        }
        if (temp[a]<menor){
            menor = temp[a];
        }

        soma += temp[a];
    }
    // Calculo da Media Aritmetica
    media = soma/ temp.length;

    // Mostrar o basico
    System.out.println("A menor temperatura foi: "+menor+"\n" +"A maior temperatura foi: "+ maior);
    System.out.println("A Média aritmética das Temperaturas é: "+ media);

    // Mostrar a Média
    System.out.println("A Seguir, as temperaturas abaixo da Média: ");
    for (int b = 0; b < temp.length; b++){
        if (temp[b]<media){
            System.out.println(temp[b]);
        }
    }

    // Busca de Dados
    double busca =0;
    while (busca!=-1){
        System.out.println("Busca de Dados" +
                "Informe o valor que gostaria de conferir (-1 para sair)");
        busca = sc.nextDouble();

        for (int c = 0; c < temp.length; c++){
            if (temp[c]==busca){
                System.out.println("Essa Temperatura foi registrada em Marte");
            }
        }
    }
}