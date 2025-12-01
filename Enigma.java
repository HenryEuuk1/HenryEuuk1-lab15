public class Enigma{

    private String rotorInit[] = {"#GNUAHOVBIPWCJQXDKRYELSZFMT",
        "#EJOTYCHMRWAFKPUZDINSXBGLQV",
        "#BDFHJLNPRTVXZACEGIKMOQSUWY",
        "#NWDKHGXZVRIFJBLMAOPSCYUTQE",
        "#TGOWHLIFMCSZYRVXQABUPEJKND"};


    private Rotor rotors[];
        
    public Enigma(int id1, int id2, int id3, String start){

        rotors = new Rotor[3];
        rotors[0] = new Rotor(rotorInit[id1-1], start.charAt(0));
        rotors[1] = new Rotor(rotorInit[id2-1], start.charAt(1));
        rotors[2] = new Rotor(rotorInit[id3-1], start.charAt(2));
        
    }


    public String decrypt(String message){        
        char[] input = message.toCharArray();
        char[] output = new char[input.length];

        for(int i = 0; i < input.length; i++){
            int m = rotors[2].indexOf(input[i]);
            int n = rotors[2].indexOf(rotors[1].charAt(m));
            output[i] = rotors[0].charAt(n);
            rotate();
        }
        String result = "";
        for(int q = 0; q < output.length;q++){
            result += output[q];
        }
        return result;
    }


    
    public String encrypt(String message){
        char[] input = message.toCharArray(); // convert string to char array
        char[] output = new char[input.length];
        for(int j = 0; j < input.length; j++){
            int a = rotors[0].indexOf(input[j]);// outer roter's index from inner roter
            int b = rotors[1].indexOf(rotors[2].charAt(a));
            output[j] = rotors[2].charAt(b);

            rotate();
        }
        String result = "";
        for(int i = 0; i < output.length;i++){
            result += output[i];
        }
        return result;
        
    }

    
    private void rotate(){
        if(rotors[0].rotate()){
            if(rotors[1].rotate()){
                rotors[2].rotate();
            }
        }
    }
    
}