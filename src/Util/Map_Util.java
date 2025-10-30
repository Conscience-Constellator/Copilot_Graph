package Util;

import java.util.Map;

public class Map_Util
{
	public static <KE,ValU> void Ad_If_Som(Map<KE,ValU> Map,KE KE,ValU ValU)
	{
		if(ValU!=null)
		{Map.put(KE,ValU);}
	}
}