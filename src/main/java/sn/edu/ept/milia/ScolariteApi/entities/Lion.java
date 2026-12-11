package sn.edu.ept.milia.ScolariteApi.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Lion extends Animal{
    public Lion(String nom){
        super(nom);
    }

    @Override
    public String toString(){
        return "Lion nom = "+getNom();
    }
}
