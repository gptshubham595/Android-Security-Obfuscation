package c1;

import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class x0 implements Choreographer.FrameCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3.g f951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o3.c f952e;

    public x0(w3.g gVar, y0 y0Var, o3.c cVar) {
        this.f951d = gVar;
        this.f952e = cVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j4) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objO;
        try {
            objO = this.f952e.h(Long.valueOf(j4));
        } catch (Throwable th) {
            objO = r3.a.o(th);
        }
        this.f951d.n(objO);
    }
}
