package CC.ConstL.Copilot;

import javax.swing.SwingUtilities;

public class MAn
{
	static
	{
		try
		{
			Class.forName("CC.ConstL.NOd_Typ");
			Class.forName("CC.ConstL.Conectn_Typ");
		}
		catch(ClassNotFoundException X)
		{throw new RuntimeException(X);}
	}
	public static void main(String[] args)
	{
		SwingUtilities.invokeLater(()->
		{
			ConstL_Win editor=new ConstL_Win();
			editor.setSize(1000,750);
			editor.setLocationRelativeTo(null);
		});
	}
}