package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.emoji2.text.f;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
class e implements f.e {

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f990b = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    private final TextPaint f991a;

    e() {
        TextPaint textPaint = new TextPaint();
        this.f991a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder b() {
        ThreadLocal threadLocal = f990b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.f.e
    public boolean a(CharSequence charSequence, int i5, int i6, int i7) {
        StringBuilder sbB = b();
        sbB.setLength(0);
        while (i5 < i6) {
            sbB.append(charSequence.charAt(i5));
            i5++;
        }
        return e2.f.a(this.f991a, sbB.toString());
    }
}
