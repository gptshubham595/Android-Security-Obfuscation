package x3;

import android.os.Handler;
import android.os.Looper;
import b4.o;
import d4.e;
import h3.i;
import java.util.concurrent.CancellationException;
import v.s1;
import w3.a0;
import w3.g;
import w3.n0;
import w3.p;
import w3.q;
import w3.x;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c extends p implements x {

    /* renamed from: f, reason: collision with root package name */
    public final Handler f3760f;

    /* renamed from: g, reason: collision with root package name */
    public final String f3761g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f3762h;

    /* renamed from: i, reason: collision with root package name */
    public final c f3763i;

    public c(Handler handler, String str, boolean z4) {
        this.f3760f = handler;
        this.f3761g = str;
        this.f3762h = z4;
        this.f3763i = z4 ? this : new c(handler, str, true);
    }

    @Override // w3.x
    public final void e(long j4, g gVar) {
        b4.g gVar2 = new b4.g(gVar, this);
        if (j4 > 4611686018427387903L) {
            j4 = 4611686018427387903L;
        }
        if (this.f3760f.postDelayed(gVar2, j4)) {
            gVar.t(new s1(2, this, gVar2));
        } else {
            m(gVar.f3668h, gVar2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f3760f == this.f3760f && cVar.f3762h == this.f3762h;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f3760f) ^ (this.f3762h ? 1231 : 1237);
    }

    @Override // w3.p
    public final void i(i iVar, Runnable runnable) {
        if (this.f3760f.post(runnable)) {
            return;
        }
        m(iVar, runnable);
    }

    @Override // w3.p
    public final boolean j(i iVar) {
        return (this.f3762h && p3.g.a(Looper.myLooper(), this.f3760f.getLooper())) ? false : true;
    }

    public final void m(i iVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        n0 n0Var = (n0) iVar.c(q.f3700e);
        if (n0Var != null) {
            n0Var.a(cancellationException);
        }
        e eVar = a0.f3649a;
        d4.d.f1088f.i(iVar, runnable);
    }

    @Override // w3.p
    public final String toString() {
        c cVar;
        String str;
        e eVar = a0.f3649a;
        c cVar2 = o.f628a;
        if (this == cVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar2.f3763i;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            str = this == cVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f3761g;
        if (string == null) {
            string = this.f3760f.toString();
        }
        if (!this.f3762h) {
            return string;
        }
        return string + ".immediate";
    }

    public c(Handler handler) {
        this(handler, null, false);
    }
}
