package main.ast.nodes.declaration;

import main.ast.nodes.Node;
import main.visitor.IVisitor;

import java.util.ArrayList;
import java.util.List;

public class Pointer extends AbstractDeclarator {
    ArrayList <Integer> constCount=new ArrayList<>();
    Integer start=0;
    Integer tempCount=0;
    public void addNumStar(){numStar++;}
    public Integer getNumStar() {
        return numStar;
    }

    public void setNumStar(Integer numStar) {
        this.numStar = numStar;
    }

    Integer numStar=0;
    public ArrayList<Integer> getConstCount() {
        return constCount;
    }

    public void setConstCount(ArrayList<Integer> constCount) {
        this.constCount = constCount;
    }

    public Integer getStart() {
        return start;
    }

    public void setStart(Integer start) {
        this.start = start;
    }

    public Integer getTempCount() {
        return tempCount;
    }

    public void setTempCount(Integer tempCount) {
        this.tempCount = tempCount;
    }

    public void setTempCount(){
        if(start==1){
            constCount.add(tempCount);
        }
        else{
            start=1;
        }
        tempCount=0;
    }
    public void addCount(){tempCount+=1;}
    @Override
    public <T> T accept(IVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
