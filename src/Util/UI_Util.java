package Util;

import CC.COd.Finishd;

import java.awt.Container;
import javax.swing.JButton;
import java.awt.event.ActionListener;

@Finishd(Is_Finishd=true)
public class UI_Util
{
	// <editor-fold desc="Butn">
	@Finishd(Is_Finishd=true)
	public static JButton MAk_Butn(String NAm,ActionListener Lisnr)
	{
		JButton Butn=new JButton(NAm);

		Butn.addActionListener(Lisnr);

		return Butn;
	}
	@Finishd(Is_Finishd=true)
	public static JButton Ad_Butn(Container To,
		String NAm,ActionListener Lisnr)
	{
		JButton Butn=MAk_Butn(NAm,Lisnr);

		To.add(Butn);
		return Butn;
	}
		@Finishd(Is_Finishd=true)
		public static void Ad_Butng(Container To,
			Object... Butng)
		{
			for(int IndX=0;
				IndX<Butng.length;
				IndX+=2)
			{
				Ad_Butn(To,
					(String)Butng[IndX],
					(ActionListener)Butng[IndX+1]);
			}
		}
		@Finishd(Is_Finishd=true)
		public static void Ad_Butng(Container To,
			String[] NAmg,
			ActionListener[] Lisnrg)
		{
			for(int IndX=0;
				IndX<NAmg.length;
				IndX+=1)
			{
				Ad_Butn(To,
					NAmg[IndX],
					Lisnrg[IndX]);
			}
		}
	//</editor-fold desc="Butn">

	@Finishd(Is_Finishd=true)
	public static ActionListener Actn_Lisnr(ActionListener Lisnr)
	{return Lisnr;}
}