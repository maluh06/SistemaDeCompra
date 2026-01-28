package Entities;

import Enuns.WorkerLevel;

import java.util.ArrayList;
import java.util.List;

public class Worker {
    private String name;
    private WorkerLevel level;
    private double baseSalary;
    private Depatment departmente;

    protected List<HourContract> hourContracts = new ArrayList<>();


    public void AddContract(HourContract contract){
        hourContracts.add(contract);
    }

    public void RemoveContract(HourContract contract){
        hourContracts.remove(contract);
    }

    public double Income(int month, int year){

        for(List x : hourContracts){

        }

        return 85;
    }


}
