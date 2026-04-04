package com.mdominguez.animaciopersonalitzada;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.ScreenUtils;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main implements ApplicationListener {
    // Número de files i columnes del spritesheet
    private static final int FRAME_COLS = 4, FRAME_ROWS = 4;

    // Declaració d'objectes que utilitzarem
    //Animation<TextureRegion> walkAnimation;
    Animation<TextureRegion> walkDownAnimation;
    Animation<TextureRegion> walkLeftAnimation;
    Animation<TextureRegion> walkRightAnimation;
    Animation<TextureRegion> walkUpAnimation;

    Animation<TextureRegion> currentAnimation;

    Texture walkSheet;
    Texture background;
    SpriteBatch spriteBatch;

    // Mesura del temps que passa per l'animació per saber en quin frame ha d'estar
    float stateTime;

    float playerWidth = 150;
    float playerHeight = 150;

    float x = 50;
    float y = 50;
    float speed = 200; // píxels per segon

    @Override
    public void create() {

        // Carreguem el spritesheet
        background = new Texture(Gdx.files.internal("background.png"));
        walkSheet = new Texture(Gdx.files.internal("spritesheet.png"));

        // Amb l'split aconseguim una matriu amb els frames del spritesheet
        TextureRegion[][] tmp = TextureRegion.split(walkSheet,
            walkSheet.getWidth() / FRAME_COLS,
            walkSheet.getHeight() / FRAME_ROWS);

        // Passem els frames segons el sentit del seu moviment
        TextureRegion[] walkDown = new TextureRegion[FRAME_COLS];
        for (int i = 0; i < FRAME_COLS; i++) {
            walkDown[i] = tmp[0][i];
        }

        TextureRegion[] walkLeft = new TextureRegion[FRAME_COLS];
        for (int i = 0; i < FRAME_COLS; i++) {
            walkLeft[i] = tmp[1][i];
        }

        TextureRegion[] walkRight = new TextureRegion[FRAME_COLS];
        for (int i = 0; i < FRAME_COLS; i++) {
            walkRight[i] = tmp[2][i];
        }

        TextureRegion[] walkUp = new TextureRegion[FRAME_COLS];
        for (int i = 0; i < FRAME_COLS; i++) {
            walkUp[i] = tmp[3][i];
        }

        /*
        TextureRegion[] walkFrames = new TextureRegion[FRAME_COLS * FRAME_ROWS];
        int index = 0;
        for (int i = 0; i < FRAME_ROWS; i++) {
            for (int j = 0; j < FRAME_COLS; j++) {
                walkFrames[index++] = tmp[i][j];
            }
        }
        */

        walkDownAnimation  = new Animation<>(0.25f, walkDown);
        walkLeftAnimation  = new Animation<>(0.25f, walkLeft);
        walkRightAnimation = new Animation<>(0.25f, walkRight);
        walkUpAnimation    = new Animation<>(0.25f, walkUp);

        currentAnimation = walkDownAnimation; // default

        spriteBatch = new SpriteBatch();
        stateTime = 0f;
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void render() {

        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        stateTime += Gdx.graphics.getDeltaTime();

        float delta = Gdx.graphics.getDeltaTime();

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            currentAnimation = walkLeftAnimation;
            x -= speed * delta;
        }

        else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            currentAnimation = walkRightAnimation;
            x += speed * delta;
        }

        else if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            currentAnimation = walkUpAnimation;
            y += speed * delta;
        }

        else if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            currentAnimation = walkDownAnimation;
            y -= speed * delta;
        }

        // Obtenim el frame correcte pel moment corresponent
        //TextureRegion currentFrame = walkAnimation.getKeyFrame(stateTime, true);
        TextureRegion currentFrame = currentAnimation.getKeyFrame(stateTime, true);

        spriteBatch.begin();
        spriteBatch.draw(background, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        spriteBatch.draw(currentFrame, x, y, playerWidth, playerHeight);
        spriteBatch.end();
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void dispose() {
        spriteBatch.dispose();
        walkSheet.dispose();
        background.dispose();
    }
}
