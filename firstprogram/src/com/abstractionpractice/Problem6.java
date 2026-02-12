package com.abstractionpractice;

interface Playable {
	void play();

	void pause();

}

class MusicPlayer implements Playable {
	@Override
	public void play() {
		System.out.println("playing music");
	}

	@Override
	public void pause() {
		System.out.println("pause music");

	}
}

class VideoPlayer implements Playable {

	@Override
	public void play() {
		System.out.println("play video");
	}

	@Override
	public void pause() {
		System.out.println("pause video");

	}

}

public class Problem6 {

	public static void main(String[] args) {
		MusicPlayer m=new MusicPlayer();
		m.play();
		m.pause();
		VideoPlayer v=new VideoPlayer();
		v.play();
		v.pause();

	}

}
