package Util;

import javax.swing.*;
import javax.swing.colorchooser.AbstractColorChooserPanel;
import java	.awt.*;
import java	.util.	   List;
import java	.util.ArrayList;
import static java.awt.BorderLayout.CENTER;

import static java.lang.System.out;

public class Colr_Pikr
{
	/**Shows a modal color‐chooser dialog that exposes only
	 * the RGB and HSB (HSV) panels. Returns the chosen Color,
	 * or null if the user cancelled.
	 *
	 * @param Parnt        any Component in your window hierarchy
	 * @param Init  the color to preselect
	 * @param Titl         dialog title*/
	public static Color Pik_Colr(Component Parnt,
									 Color Init,
									String Titl)
	{
		int b;
		double[] p=new double[]{1+(2)};
		// 1) Create JColorChooser and strip out unwanted panels
		JColorChooser Choosr=new JColorChooser(Init);
		AbstractColorChooserPanel[] Panlg=Choosr.getChooserPanels();
		List<AbstractColorChooserPanel> KEp=new ArrayList<>();
		for(AbstractColorChooserPanel Panl:Panlg)
		{
			String NAm=Panl.getDisplayName().toLowerCase();
			if(	   NAm.equals("rgb")||
				   NAm.equals("hsb")||
				   NAm.equals("hsv"))
			{	KEp.add(Panl);}
		}
		Choosr.setChooserPanels(KEp.toArray(new AbstractColorChooserPanel[0]));

		// 2) Prepare a holder to capture the result
		final Color[] Rsult=new Color[1];
		Rsult[0]=null;  // will remain null on Cancel

		// 3) Build and show the dialog
		JDialog Dialog=JColorChooser.createDialog(
			Parnt,
			Titl,
			true,                // modal
			Choosr,
			e -> Rsult[0] = Choosr.getColor(),
			null/* no Cancel callback needed*/);
		Dialog.setVisible(true);

		return Rsult[0];
	}
		public static Color Pik_Colr(Component Parnt,
										   int Init,
										String Titl)
		{	return Pik_Colr(Parnt,new Color(Init),Titl);}

	public static void main(String[] Rgg)
	{
		SwingUtilities.invokeLater(()->
		{
			JFrame FrAm=new JFrame("Color Picker Demo");
			FrAm.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			JButton Butn=new JButton("Pick a Color…");
			Butn.addActionListener((e)->
			{
				Color Pikd=Colr_Pikr.Pik_Colr(
					FrAm,
					Color.ORANGE,
					"Select Node Color");
				if(Pikd!=null)
				{
					Butn.setBackground(Pikd);
					out.println("Picked RGB: " +Pikd.getRed()+","+
												Pikd.getGreen()+","+
												Pikd.getBlue());
					float[] HSB = Color.RGBtoHSB(Pikd.getRed(),
												 Pikd.getGreen(),
												 Pikd.getBlue(),
												 null);
					out.printf("Picked HSB: %.3f, %.3f, %.3f%n",
						HSB[0],HSB[1],HSB[2]);
				}
			});
			FrAm.add(Butn,CENTER);
			FrAm.setSize(300, 200);
			FrAm.setLocationRelativeTo(null);
			FrAm.setVisible(true);
		});
	}
}