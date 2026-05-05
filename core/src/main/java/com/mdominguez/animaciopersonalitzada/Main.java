package com.mdominguez.animaciopersonalitzada;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Main implements ApplicationListener {
    private static final int FRAME_COLS = 4, FRAME_ROWS = 4;

    Animation<TextureRegion> walkDownAnimation;
    Animation<TextureRegion> walkLeftAnimation;
    Animation<TextureRegion> walkRightAnimation;
    Animation<TextureRegion> walkUpAnimation;
    Animation<TextureRegion> currentAnimation;

    Texture walkSheet;
    Texture background;
    SpriteBatch spriteBatch;

    float stateTime;

    float playerWidth = 150;
    float playerHeight = 150;

    float x = 50;
    float y = 50;
    float speed = 200;

    @Override
    public void create() {
        background = new Texture(Gdx.files.internal("background.png"));
        walkSheet = new Texture(Gdx.files.internal("spritesheet.png"));

        TextureRegion[][] tmp = TextureRegion.split(walkSheet,
            walkSheet.getWidth() / FRAME_COLS,
            walkSheet.getHeight() / FRAME_ROWS);

        TextureRegion[] walkDown = new TextureRegion[FRAME_COLS];
        TextureRegion[] walkLeft = new TextureRegion[FRAME_COLS];
        TextureRegion[] walkRight = new TextureRegion[FRAME_COLS];
        TextureRegion[] walkUp = new TextureRegion[FRAME_COLS];

        for (int i = 0; i < FRAME_COLS; i++) {
            walkDown[i] = tmp[0][i];
            walkLeft[i] = tmp[1][i];
            walkRight[i] = tmp[2][i];
            walkUp[i] = tmp[3][i];
        }

        walkDownAnimation  = new Animation<>(0.25f, walkDown);
        walkLeftAnimation  = new Animation<>(0.25f, walkLeft);
        walkRightAnimation = new Animation<>(0.25f, walkRight);
        walkUpAnimation    = new Animation<>(0.25f, walkUp);

        currentAnimation = walkDownAnimation;

        spriteBatch = new SpriteBatch();
        stateTime = 0f;
    }

    @Override
    public void render() {
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        float delta = Gdx.graphics.getDeltaTime();
        stateTime += delta;

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            currentAnimation = walkLeftAnimation;
            x -= speed * delta;
        } else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            currentAnimation = walkRightAnimation;
            x += speed * delta;
        } else if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            currentAnimation = walkUpAnimation;
            y += speed * delta;
        } else if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            currentAnimation = walkDownAnimation;
            y -= speed * delta;
        }

        x = Math.max(0, Math.min(x, Gdx.graphics.getWidth() - playerWidth));
        y = Math.max(0, Math.min(y, Gdx.graphics.getHeight() - playerHeight));

        TextureRegion currentFrame = currentAnimation.getKeyFrame(stateTime, true);

        spriteBatch.begin();
        spriteBatch.draw(background, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        spriteBatch.draw(currentFrame, x, y, playerWidth, playerHeight);
        spriteBatch.end();
    }

    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}

    @Override
    public void dispose() {
        spriteBatch.dispose();
        walkSheet.dispose();
        background.dispose();
    }
}
