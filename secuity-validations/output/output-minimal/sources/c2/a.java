package c2;

import android.app.Activity;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.k;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.lifecycle.y;
import i.c1;
import k2.d;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a extends Activity implements o, d.a {

    /* renamed from: m, reason: collision with root package name */
    private final c1 f1399m = new c1(0, 1, null);

    /* renamed from: n, reason: collision with root package name */
    private final p f1400n = new p(this);

    @Override // k2.d.a
    public boolean b(KeyEvent keyEvent) {
        n.e(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        n.e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        n.d(decorView, "getDecorView(...)");
        if (d.d(decorView, keyEvent)) {
            return true;
        }
        return d.e(this, decorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        n.e(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        n.d(decorView, "getDecorView(...)");
        if (d.d(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public k f() {
        return this.f1400n;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        y.f1175n.c(this);
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        n.e(bundle, "outState");
        this.f1400n.m(k.b.f1123o);
        super.onSaveInstanceState(bundle);
    }
}
