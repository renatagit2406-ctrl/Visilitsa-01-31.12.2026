import java.util.HashSet;
import java.util.Set;

import java.util.Scanner;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public  class Main{
    // методы


    public static char[] NewMaska(String slova,char[] massive, char bukva){

            char[] MassiveIsSlova =new char[slova.length()];
            for(int i=0;i<MassiveIsSlova.length;i++){
                MassiveIsSlova[i]=slova.charAt(i);
            }
            for(int i=0;i<MassiveIsSlova.length;i++){
                if(MassiveIsSlova[i]==bukva && MassiveIsSlova[i]!=massive[i]){
                    massive[i]=bukva;
                }}
                return massive;


    }
    public static boolean Point (String slova,char[] massive, char bukva) {
        int t = 0;
        char[] MassiveIsSlova = new char[slova.length()];
        for (int i = 0; i < MassiveIsSlova.length; i++) {
            MassiveIsSlova[i] = slova.charAt(i);
        }
        boolean flag = false;
        for (int i = 0; i < MassiveIsSlova.length; i++) {
            if (MassiveIsSlova[i] == bukva) {
                flag = true;
            }}
            return flag;


    }
public  static boolean Victory(char[] MassiveIsSlova){

    boolean flag = true;
    for (int i = 0; i < MassiveIsSlova.length; i++) {
        if (MassiveIsSlova[i] == '_' ) {
            flag=false;
        }}
    return flag;
    }

        public static void Picture(int k){
            if (k == 0) {
                System.out.println("""
                +---+
                |   |
                    |
                    |
                    |
                    |
                =========""");
            } else if (k == 1) {
                System.out.println("""
                +---+
                |   |
                O   |
                    |
                    |
                    |
                =========""");
        }else if (k == 2) {
                System.out.println("""
                +---+
                |   |
                O   |
                |   |
                    |
                    |
                    |
                =========""");
            }else if (k == 3) {
                System.out.println("""
                +---+
                |   |
                O   |
                |   |
              (   ) |
                    |
                    |
                =========""");
            }else if (k == 4) {
                System.out.println("""
                +---+
                |   |
                O   |
                |   |
             /(   ) |
                    |
                    |
                =========""");
            }else if (k == 5) {
                System.out.println("""
              +-----+
              |     |
              O     |
              |     |
           /(   )\\ |
                    |
                    |
                =========""");
            }else if (k == 6) {
                System.out.println("""
                     +-----+
                     |     |
                     O     |
                     |     |
                  /(   )\\ |
                    /      |
                           |     
                     =========""");
            }else if (k == 7) {
                System.out.println("""
                     +-----+
                     |     |
                     O     |
                     |     |
                  /(   )\\ |
                    / \\   |
                           |     
                     =========""");
        }}

    public static String getRandomWord() throws Exception {
        List<String> words = new ArrayList<>();
        Scanner fileScanner = new Scanner(new File("/Users/macmac/words.txt"));

        while (fileScanner.hasNextLine()) {
            String word = fileScanner.nextLine().trim().toLowerCase();
            if (!word.isEmpty()) {
                words.add(word);
            }
        }
        fileScanner.close();

        Random rnd = new Random();
        int index = rnd.nextInt(words.size());
        return words.get(index);
    }






    public static void main(String[] args) throws Exception{
        Scanner  sc =new Scanner(System.in);


        while(true){
            System.out.println("Добро пожаловать в всилицу! Введите 1 - если хотите сыграть или 2 - если хотите завершить :)");
            int choice =sc.nextInt();
            if(choice==2){
                break;
            }
            if(choice==1){

                String SecretWord = getRandomWord();

        //массив
        char[] maskaOne=new char[SecretWord.length()];

        //заполняем маску
        for(int i=0;i<maskaOne.length;i++){
            maskaOne[i]='_';
        }
        Set<Character> usedLetters = new HashSet<>();
        // буква,пользователем вводится
        int k=0;
        while(k<7){
            Picture(k);
            System.out.println("маска:");
            System.out.println(maskaOne);
            System.out.println();
        char Bukva =sc.next().charAt(0);
        char bukva=Character.toLowerCase(Bukva);


        boolean proverka = usedLetters.contains(bukva);
        if(proverka==true){
            System.out.println("Эту букву уже вводили!");
            continue;
        }

        boolean first =usedLetters.add(bukva);


        if(Point(SecretWord,maskaOne,bukva)==true){
            System.out.println(NewMaska(SecretWord,maskaOne,bukva));}
        else{
            k+=1;}
            System.out.println();
            System.out.println("У вас осталось "+(7-k) + " попыток :)");
            System.out.println();
            if(Victory(maskaOne)==true){

                System.out.println("Вы победили!!!");

                        break;
            }

            if(k==7){
                System.out.println("Вы проиграли ! попытки закончились!");
                break;
            }





    }

       }}}}




