package t2;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import b1.m;
import z3.b0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class k implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f2906a;

    public k(i iVar) {
        this.f2906a = iVar;
    }

    public final void onBackCancelled() {
        i iVar = this.f2906a;
        m mVar = iVar.f2889a;
        if (mVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!iVar.f2890b) {
            mVar.n(iVar, null);
        }
        e eVar = (e) mVar.f450b;
        eVar.getClass();
        if (iVar.equals(eVar.f2896f) && -1 == eVar.f2895e) {
            eVar.b();
            eVar.f2895e = 0;
            eVar.f2896f = null;
            b0 b0Var = eVar.f2891a;
            b0Var.getClass();
            b0Var.i(null, f.f2900a);
        }
        iVar.f2890b = false;
    }

    public final void onBackInvoked() {
        this.f2906a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        p3.g.e(backEvent, "backEvent");
        b bVarC = o1.b.c(backEvent);
        i iVar = this.f2906a;
        m mVar = iVar.f2889a;
        if (mVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (iVar.f2890b) {
            e eVar = (e) mVar.f450b;
            eVar.getClass();
            if (iVar.equals(eVar.f2896f) && -1 == eVar.f2895e) {
                eVar.b();
                b0 b0Var = eVar.f2891a;
                g gVar = new g(bVarC);
                b0Var.getClass();
                b0Var.i(null, gVar);
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        p3.g.e(backEvent, "backEvent");
        b bVarC = o1.b.c(backEvent);
        i iVar = this.f2906a;
        m mVar = iVar.f2889a;
        if (mVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (iVar.f2890b) {
            return;
        }
        mVar.n(iVar, bVarC);
        iVar.f2890b = true;
    }
}
