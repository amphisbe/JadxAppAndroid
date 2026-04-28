package com.unity3d.services.ads.adunit;

/* JADX INFO: loaded from: classes4.dex */
public class AdUnitMotionEvent {
    private int _action;
    private int _deviceId;
    private long _eventTime;
    private boolean _isObscured;
    private float _pressure;
    private float _size;
    private int _source;
    private int _toolType;
    private float _x;
    private float _y;

    public AdUnitMotionEvent(int i7, boolean z3, int i9, int i10, int i11, float f5, float f10, long j, float f11, float f12) {
        this._action = i7;
        this._isObscured = z3;
        this._toolType = i9;
        this._source = i10;
        this._deviceId = i11;
        this._x = f5;
        this._y = f10;
        this._eventTime = j;
        this._pressure = f11;
        this._size = f12;
    }

    public int getAction() {
        return this._action;
    }

    public int getDeviceId() {
        return this._deviceId;
    }

    public long getEventTime() {
        return this._eventTime;
    }

    public float getPressure() {
        return this._pressure;
    }

    public float getSize() {
        return this._size;
    }

    public int getSource() {
        return this._source;
    }

    public int getToolType() {
        return this._toolType;
    }

    public float getX() {
        return this._x;
    }

    public float getY() {
        return this._y;
    }

    public boolean isObscured() {
        return this._isObscured;
    }
}
