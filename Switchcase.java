import javax.swing.JOptionPane;

public class Switchcase {
    public static void main (String [] args) {
        String operador = JOptionPane.showInputDialog("Digite");
        int num1 = 10, num2= 5;
        int resultado;

        switch(operador){
        case "+":
        resultado = num1 + num2;
        JOptionPane.showMessageDialog(null,"soma"+ resultado);
        break;
        
        case "-":
        resultado = num1 - num2;
        JOptionPane.showMessageDialog(null,"Subitração"+ resultado);
        break;

        case "*":
        resultado = num1 * num2;
        JOptionPane.showMessageDialog(null,"Multiplicação"+ resultado);
        break;

    
        case "/":
        if (num2 != 0){
        resultado = num1 * num2;
        JOptionPane.showMessageDialog(null,"Divisão"+ resultado);
        } else{
            System.err.println("error: divisão por zero");
        }
        break;

        }

       
        
    
    
    
    
    
    
    
    
    
    }
    
    
    







    }