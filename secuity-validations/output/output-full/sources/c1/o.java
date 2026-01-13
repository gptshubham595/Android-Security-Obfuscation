package c1;

import android.os.Build;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        i.b0 b0Var = w.L0;
        synchronized (b0Var) {
            try {
                int i4 = 0;
                if (Build.VERSION.SDK_INT < 30) {
                    Object[] objArr = b0Var.f1470a;
                    int i5 = b0Var.f1471b;
                    while (i4 < i5) {
                        w wVar = (w) objArr[i4];
                        boolean showLayoutBounds = wVar.getShowLayoutBounds();
                        Class cls = w.I0;
                        wVar.setShowLayoutBounds(k0.l());
                        if (showLayoutBounds != wVar.getShowLayoutBounds()) {
                            w.m(wVar.getRoot());
                        }
                        i4++;
                    }
                } else {
                    Object[] objArr2 = b0Var.f1470a;
                    int i6 = b0Var.f1471b;
                    while (i4 < i6) {
                        w.m(((w) objArr2[i4]).getRoot());
                        i4++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
