package b4;

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f606d = 0;

    /* renamed from: e, reason: collision with root package name */
    public Runnable f607e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w3.p f608f;

    public g(w3.g gVar, x3.c cVar) {
        this.f607e = gVar;
        this.f608f = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        switch (this.f606d) {
            case 0:
                h hVar = (h) this.f608f;
                w3.p pVar = hVar.f611g;
                int i4 = 0;
                while (true) {
                    try {
                        this.f607e.run();
                    } catch (Throwable th) {
                        w3.u.g(h3.j.f1457d, th);
                    }
                    Runnable runnableM = hVar.m();
                    if (runnableM != null) {
                        this.f607e = runnableM;
                        i4++;
                        if (i4 >= 16 && pVar.j(hVar)) {
                            pVar.i(hVar, this);
                            break;
                        }
                    } else {
                        break;
                    }
                }
                break;
            default:
                ((w3.g) this.f607e).z((x3.c) this.f608f);
                break;
        }
    }

    public g(h hVar, Runnable runnable) {
        this.f608f = hVar;
        this.f607e = runnable;
    }
}
