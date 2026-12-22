package org.golde.bukkit.corpsereborn;

import org.bukkit.Bukkit;

public enum ServerVersion {
	v1_8,
	v1_8_R3,
	v1_12,
	v1_12_R1,
	UNKNOWN;

	public ServerVersion getNiceVersion(){
		switch(this){
		case v1_8_R3: return v1_8;
		case v1_12_R1: return v1_12;
		default: return UNKNOWN;
		}
	}
	
	public static String getParenthesesContent(String str){
        return str.substring(str.indexOf('(')+1,str.indexOf(')'));
    }
	
	public static String rawMcVersion = getParenthesesContent(Bukkit.getVersion()).replaceAll("MC: ", "");
	
	public static ServerVersion fromClass(String clazz){
		
		switch(clazz){
		case "v1_8_R3": return v1_8_R3;
		case "v1_12_R1": return v1_12_R1;
		default: return UNKNOWN;
		}
	}
}
