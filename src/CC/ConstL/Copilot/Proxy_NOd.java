package CC.ConstL.Copilot;

public class Proxy_NOd //extends NOd
{
	private NOd Principl;
		public NOd Get_Principl()
		{	return Principl;   }
		public void Set_Principl(NOd Principl)
		{	this.Principl=Principl;   }

	public Proxy_NOd(NOd Principl)
	{
		Set_Principl(Principl);
	}
}