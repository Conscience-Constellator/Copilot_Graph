package CC.ConstL.Copilot;

import CC.COd.Finishd;
import CC.COd.Lin_DclAr;
import CC.COd.Neds_Ovrid;
import static CC.COd.Neds_Ovrid.*;

import CC.Encycloped.Abs.Scal.Gom.RL_LOc_Havr;
import java.awt.event.MouseEvent;

import static java.lang.System.out;

public class Drag_RsOrc
{
	public RL_LOc_Havr  Dragd_Object=null;
		public double[] Drag_From_LOc=new double[3];
		public boolean Drag_Blokd=false,
				 Dfalt_Drag_Blokd=false;
		public Object Drag_EvNt=null;
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final RL_LOc_Havr  Get_Dragd_Object()
		{return Dragd_Object;}
		@Lin_DclAr @Neds_Ovrid(NEds=No) @Finishd(Is_Finishd=true)
		public final	 boolean   Is_Dragng_Object()
		{return Get_Dragd_Object()!=null;}
		public boolean Anounc_Drag=false;
		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public              void StRt_Dragng_Object(NOd Object,MouseEvent EvNt)
		{
			Dragd_Object=Object;
			Drag_EvNt	=EvNt  ;
			if(Object!=null)
			{
				if(!Drag_Blokd)
				{
					if(Anounc_Drag)
					{	out.println("Began dragging.");   }

					  Object.Get_LOc_CoP_As_ArA(Drag_From_LOc);
				}
				else
				{
					if(Anounc_Drag)
					{	out.println(	  "Dragging blocked.");   }
				}
			}
		}

		@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
		public void Nd_Object_Drag()
		{
			if(Dragd_Object!=null)
			{
				if(Anounc_Drag)
				{	out.println("Done dragging.");   }

				Dragd_Object=null;
				Drag_EvNt	=null;
			}
			Drag_Blokd=Dfalt_Drag_Blokd;
		}
			@Lin_DclAr @Neds_Ovrid(NEds=Ok) @Finishd(Is_Finishd=true)
			public void Cancl_Object_Drag()
			{
				out.println("(Twas canceled).");

				if(Get_Dragd_Object() instanceof RL_LOc_Havr Object)
				{											 Object.UpdAt_LOc(Drag_From_LOc);}
				Nd_Object_Drag();
				Drag_Blokd=true;
			}

	@Finishd(Is_Finishd=true)
	public Drag_RsOrc(boolean Dfalt_Drag_Blokd)
	{this.Dfalt_Drag_Blokd=	  Dfalt_Drag_Blokd;}
		@Finishd(Is_Finishd=true)
		public Drag_RsOrc()
		{this(false);}
}