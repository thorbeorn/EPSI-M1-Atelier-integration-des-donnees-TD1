package fr.thorbeorn.ATLIntegrationDonnee;

import fr.thorbeorn.ATLIntegrationDonnee.Masters.Master;

public class Main {

	public static void main(String[] args) {
		Master master01 = new Master("toto", "local", "csv", "");
		master01.getData().show();
		master01.getData().describe();
	}
}
