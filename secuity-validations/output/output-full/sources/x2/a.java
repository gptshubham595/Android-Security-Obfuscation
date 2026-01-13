package x2;

import android.os.Bundle;
import androidx.lifecycle.l0;
import androidx.lifecycle.p;
import androidx.lifecycle.w;
import b.d;
import com.example.sample.MainActivity;
import java.util.LinkedHashMap;
import x1.c;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final MainActivity f3752a;

    /* renamed from: b, reason: collision with root package name */
    public final l0 f3753b;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3756e;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f3757f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f3758g;

    /* renamed from: c, reason: collision with root package name */
    public final c f3754c = new c(1);

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f3755d = new LinkedHashMap();

    /* renamed from: h, reason: collision with root package name */
    public boolean f3759h = true;

    public a(MainActivity mainActivity, l0 l0Var) {
        this.f3752a = mainActivity;
        this.f3753b = l0Var;
    }

    public final void a() {
        w wVar = this.f3752a.f38d;
        if (wVar.f234c != p.f217e) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f3756e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f3753b.a();
        wVar.a(new d(2, this));
        this.f3756e = true;
    }
}
