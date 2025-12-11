package org.example;


import java.util.ArrayList;
import java.util.List;

class Pizza{
    String masa;
    String salsa;
    boolean queso;
    List<String> extras = new ArrayList<>();

    @Override
    public String toString(){
        return "Pizza \nmasa: "+ masa + ". \nsalsa:" + salsa +" \nqueso: " + queso + " extras: " + extras + " " ;

    }
}
//Interface
interface IPizzaBuilder{
    void reset();
    void setMasa(String masa);
    void setSalsa(String salsa);
    void setQueso(boolean queso);
    void setExtras(String extras);
    Pizza build();
}

//COncrete BUilder

class PizzaBuilderConcrete implements IPizzaBuilder{
    private Pizza pizza;

    public PizzaBuilderConcrete() {
        reset();
    }
    @Override
    public void reset() {
        pizza = new Pizza();
    }
    @Override
    public void setMasa(String masa)   {
        pizza.masa = masa;
    }
    @Override
    public void setSalsa(String salsa) {
        pizza.salsa = salsa;
    }
    @Override
    public void setQueso(boolean queso)    {
        pizza.queso = queso;
    }
    @Override
    public void setExtras(String extras)     {
        pizza.extras.add(extras);
    }
    @Override public Pizza build()           {
        return pizza;
    }
}


//Director
class PizzaDirector{
    private IPizzaBuilder builder;
    public PizzaDirector(IPizzaBuilder builder ){
        this.builder = builder;
    }
    public Pizza BuildMargarita() {
        builder.reset();
        builder.setMasa("fina");
        builder.setSalsa("tomate");
        builder.setQueso(true);
        builder.setExtras("albahaca");
        return builder.build();
    }
    public Pizza BuildBBQ() {
        builder.reset();
        builder.setMasa("gruesa");
        builder.setSalsa("bbq");
        builder.setQueso(true);
        builder.setExtras("jamón");
        builder.setExtras("cebolla");
        return builder.build();
    }
    public Pizza TresQuesos() {
        builder.reset();

        builder.setQueso(true);
        builder.setExtras("queso de cabra");
        builder.setExtras("queso chaqueno");
        builder.setExtras("queso azul");
        return builder.build();
    }
}

public class Builder {
    public static void main(String[] args){
        IPizzaBuilder builder = new PizzaBuilderConcrete();
        PizzaDirector director = new PizzaDirector(builder);

        Pizza Marga = director.BuildMargarita();
        Pizza BBQ = director.BuildBBQ();
        Pizza tres = director.TresQuesos();

        System.out.println( "Margarita " +  Marga);
        System.out.println( "BBQ " + BBQ);
    System.out.println("Tres Quesos " + tres );
    }


}