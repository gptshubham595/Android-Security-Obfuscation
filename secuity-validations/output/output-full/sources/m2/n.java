package m2;

import android.os.Trace;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class n implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i4 = e2.a.f1115a;
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (j.f2196k != null) {
                j.a().c();
            }
            Trace.endSection();
        } catch (Throwable th) {
            int i5 = e2.a.f1115a;
            Trace.endSection();
            throw th;
        }
    }
}
