public class Concept_of_String_args{
    public static void main(String[] args){
        System.out.println("Number of arguments are " + args.length);

        for(int i=0; i<args.length; i++){
            System.out.println("Argument " + i + " is: " + args[i]);
        }
    }
}

//in Terminal, run like this:
//javac Concept_of_String_args.java
//java Concept_of_String_args arg1 arg2 arg3