package Engine;

import java.io.IOException;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Sound {
	
	AudioInputStream sound;
	Clip clip;
	boolean repeat;
	
	Sound(String path, boolean repeat, float volume){
		try {
			AudioInputStream sound = AudioSystem.getAudioInputStream(this.getClass().getResource(path));
			this.sound = sound;
			clip = AudioSystem.getClip();
			clip.open(sound);
			setVolume(clip, (float) volume);
			this.repeat = repeat;
		} catch (UnsupportedAudioFileException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (LineUnavailableException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void playSound() {
		clip.setFramePosition(0);
		if(repeat)
			clip.loop(100000);
		else
			clip.start();
	}
	
	public void stopSound() {
		clip.setFramePosition((int)sound.getFrameLength() - 1);
	}
	
	public double lenght() {
		AudioFormat format = sound.getFormat();
		long frames = sound.getFrameLength();
		double duration = (frames + 0.0) / format.getFrameRate();
		return duration;
	}
	
	private void setVolume(Clip clip, float volume) {
	    if (volume < 0f || volume > 1f)
	        throw new IllegalArgumentException("Volume not valid: " + volume);
	    FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);        
	    gainControl.setValue(20f * (float) Math.log10(volume));
	}
	
}
