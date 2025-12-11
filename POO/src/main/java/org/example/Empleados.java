package org.example;


import java.util.ArrayList;

abstract class Empleado {
    protected String name;
    protected double salario;

    public Empleado(String name){
        this.name = name;
//        this.salario = salario;
    }
    abstract double CalcularSalario();
}


class EmpleadoFijo extends Empleado {
    private double salarioMes;

    public EmpleadoFijo(String name,double salarioMes){
        super(name);
        this.salarioMes = salarioMes;

    }
    @Override
    double CalcularSalario(){
        return salarioMes;
    }

}
class EmpleadoHoras extends Empleado {
    private double salarioHoras;
    private double tarifaHora;

    public EmpleadoHoras (String name, double salarioHoras,double tarifaHora){
        super(name);
        this.salarioHoras = salarioHoras;
        this.tarifaHora = tarifaHora;
    }

    public EmpleadoHoras(String name) {
        super(name);
    }

    @Override
    double CalcularSalario(){
        return salarioHoras * tarifaHora;
    }
}

public  class Empleados {
    public static void  main(String[] args){
        ArrayList<Empleado> empleados = new ArrayList<>();
        empleados.add(new EmpleadoFijo("Luciana",3000) );
        empleados.add(new EmpleadoHoras("Daniel", 100,24));
        for(Empleado empleado :  empleados){
            if(empleado instanceof EmpleadoFijo){
                System.out.println("El salario del fijo es:" + empleado.CalcularSalario());
            } else if (empleado instanceof EmpleadoHoras) {
                System.out.println("EL salrio del de horas es:"+ empleado.CalcularSalario());
            }
        }
        double salarioTotal= 0;
        for(Empleado empleado :  empleados){
            salarioTotal += empleado.CalcularSalario();

        }
        System.out.println("El salarios de los empleados es :" + salarioTotal);


    }

}