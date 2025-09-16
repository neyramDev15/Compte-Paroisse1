/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package compteparoisse1;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HP
 */
public class OperationService {
    private final List<Operation> operations=new ArrayList<>();
    
    public void ajouterOperationC(Operation ope){
        operations.add(ope);
    }
    public List<Operation> getAllOperation(){
        return operations;
    }
    
}
