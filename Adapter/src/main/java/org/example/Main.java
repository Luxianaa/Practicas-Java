package org.example;

interface IEnchufeAmerciano{
    void plugIn();
}

class EnchufeAmericanoConcreto implements IEnchufeAmerciano{
    @Override
    public void plugIn(){
        System.out.println("Enc Americanoo");
    }
}

//europeo
class EnchufeEuropeo{
    public void conectar(){
        System.out.println("EUropeo conectado");
    }
}

class AdapterEuropeo implements IEnchufeAmerciano{
    private EnchufeEuropeo eu;
    public AdapterEuropeo(EnchufeEuropeo eu){
        this.eu = eu;
    }
    @Override
    public void plugIn(){
        eu.conectar();
    }
}
public class Main {
    static void useEnc(IEnchufeAmerciano enchufe){
        enchufe.plugIn();
    }
    public static void main(String[] args) {
        IEnchufeAmerciano am = new EnchufeAmericanoConcreto();
        useEnc(am);

        EnchufeEuropeo eu = new EnchufeEuropeo();
        IEnchufeAmerciano adapter = new AdapterEuropeo(eu);
        useEnc(adapter);
    }
}