package m2;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class x implements Spannable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f2241d = false;

    /* renamed from: e, reason: collision with root package name */
    public Spannable f2242e;

    public x(Spannable spannable) {
        this.f2242e = spannable;
    }

    public final void a() {
        Spannable spannable = this.f2242e;
        if (!this.f2241d) {
            if ((Build.VERSION.SDK_INT < 28 ? new a2.b(17) : new w(17)).j(spannable)) {
                this.f2242e = new SpannableString(spannable);
            }
        }
        this.f2241d = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i4) {
        return this.f2242e.charAt(i4);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f2242e.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f2242e.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f2242e.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f2242e.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f2242e.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i4, int i5, Class cls) {
        return this.f2242e.getSpans(i4, i5, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f2242e.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i4, int i5, Class cls) {
        return this.f2242e.nextSpanTransition(i4, i5, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f2242e.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i4, int i5, int i6) {
        a();
        this.f2242e.setSpan(obj, i4, i5, i6);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i4, int i5) {
        return this.f2242e.subSequence(i4, i5);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f2242e.toString();
    }
}
