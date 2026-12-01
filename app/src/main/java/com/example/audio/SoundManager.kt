package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.SoundPool
import com.example.R

class SoundManager(private val context: Context) {

    private var bgmPlayer: MediaPlayer? = null
    private var soundPool: SoundPool? = null
    private var clueSfxId: Int = 0
    private var correctSfxId: Int = 0
    private var wrongSfxId: Int = 0
    private var clickSfxId: Int = 0
    private var sfxLoaded = false

    private var musicEnabled = true
    private var sfxEnabled = true
    private var baseVolume = 0.55f
    private var isAssessmentDucking = false
    private var isAppForeground = true

    init {
        try {
            val attrs = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
            soundPool = SoundPool.Builder()
                .setMaxStreams(4)
                .setAudioAttributes(attrs)
                .build()
                .apply {
                    setOnLoadCompleteListener { _, _, status ->
                        if (status == 0) sfxLoaded = true
                    }
                    clueSfxId = load(context, R.raw.sfx_clue, 1)
                    correctSfxId = load(context, R.raw.sfx_correct, 1)
                    wrongSfxId = load(context, R.raw.sfx_wrong, 1)
                    clickSfxId = load(context, R.raw.sfx_click, 1)
                }
        } catch (_: Throwable) {
            soundPool = null
        }
    }

    fun applySettings(musicOn: Boolean, sfxOn: Boolean, volume: Float, duckForAssessment: Boolean) {
        musicEnabled = musicOn
        sfxEnabled = sfxOn
        baseVolume = volume.coerceIn(0f, 1f)
        isAssessmentDucking = duckForAssessment
        updateBgmPlayback()
    }

    fun onForegroundChanged(foreground: Boolean) {
        isAppForeground = foreground
        updateBgmPlayback()
    }

    private fun ensureBgmPlayer(): MediaPlayer? {
        if (bgmPlayer != null) return bgmPlayer
        return try {
            MediaPlayer.create(context.applicationContext, R.raw.bgm_academy_mystery)?.apply {
                isLooping = true
            }.also { bgmPlayer = it }
        } catch (_: Throwable) {
            null
        }
    }

    private fun updateBgmPlayback() {
        try {
            if (!musicEnabled || !isAppForeground) {
                bgmPlayer?.let {
                    if (it.isPlaying) it.pause()
                }
                return
            }

            val player = ensureBgmPlayer() ?: return
            val effectiveVol = if (isAssessmentDucking) baseVolume * 0.45f else baseVolume
            player.setVolume(effectiveVol, effectiveVol)
            if (!player.isPlaying) {
                player.start()
            }
        } catch (_: Throwable) {
            // Safe ignore if device audio hardware is unavailable
        }
    }

    fun playClick() {
        playSfx(clickSfxId, 0.55f)
    }

    fun playClueDiscovered() {
        playSfx(clueSfxId, 0.85f)
    }

    fun playCorrect() {
        playSfx(correctSfxId, 0.90f)
    }

    fun playWrong() {
        playSfx(wrongSfxId, 0.85f)
    }

    private fun playSfx(soundId: Int, gain: Float) {
        if (!sfxEnabled || !sfxLoaded || soundId == 0) return
        try {
            val sfxBase = maxOf(baseVolume, 0.5f)
            val vol = (sfxBase * gain).coerceIn(0.20f, 1f)
            soundPool?.play(soundId, vol, vol, 1, 0, 1f)
        } catch (_: Throwable) {
            // Safe ignore
        }
    }

    fun release() {
        try {
            bgmPlayer?.stop()
        } catch (_: Throwable) {
        }
        try {
            bgmPlayer?.release()
        } catch (_: Throwable) {
        }
        bgmPlayer = null
        try {
            soundPool?.release()
        } catch (_: Throwable) {
        }
        soundPool = null
    }
}
