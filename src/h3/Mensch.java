package h3;

public class Mensch {

    public String name;
    public int alter;
    public int gebJahr;

    public void setName(String name){
        this.name = name;
        
    }

    public void setGebJahr(int  gebJahr){
        this.gebJahr = gebJahr;
    }

    public void setAlter(int alter){
        this.alter = 2025 - gebJahr;
    }

    public String getName(){
        return this.name;
    }

    public int getAlter(){
        return this.alter;
    }

    public int getGebJahr(){
        return this.gebJahr;
    }

}