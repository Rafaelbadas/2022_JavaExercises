import javax.swing.JOptionPane;


public class ExerciciosSwitchCase1 {

    
    public static void main(String[] args) {
        int idade=Integer.parseInt(JOptionPane.showInputDialog("Insira sua idade: "));
        switch(idade){
            case 0: case 1: case 2: case 3: case 4:
                JOptionPane.showMessageDialog(null, "Não permitido","Natação",JOptionPane.INFORMATION_MESSAGE);
            break;
            case 5: case 6: case 7:
                JOptionPane.showMessageDialog(null, "Infantil A","Natação",JOptionPane.INFORMATION_MESSAGE);
            break;
            case 8: case 9: case 10:case 11:
                JOptionPane.showMessageDialog(null, "Infantil B","Natação",JOptionPane.INFORMATION_MESSAGE);
            break;
            case 12: case 13:
                JOptionPane.showMessageDialog(null, "Juvenil A","Natação",JOptionPane.INFORMATION_MESSAGE);
            break;
            case 14: case 15: case 16: case 17:
                JOptionPane.showMessageDialog(null, "Juvenil B","Natação",JOptionPane.INFORMATION_MESSAGE);
            break;
            case 18:
                JOptionPane.showMessageDialog(null, "Adultos","Natação",JOptionPane.INFORMATION_MESSAGE);
            break;
            default:
                JOptionPane.showMessageDialog(null, "Adultos","Natação",JOptionPane.INFORMATION_MESSAGE);
                
        }
        
        
        
    }
    
}
