package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
class q implements Spannable {

    /* renamed from: m, reason: collision with root package name */
    private boolean f1077m = false;

    /* renamed from: n, reason: collision with root package name */
    private Spannable f1078n;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class a {
        static IntStream a(CharSequence charSequence) {
            return charSequence.chars();
        }

        static IntStream b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class b {
        b() {
        }

        boolean a(CharSequence charSequence) {
            return false;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.q.b
        boolean a(CharSequence charSequence) {
            return r.a(charSequence);
        }
    }

    q(Spannable spannable) {
        this.f1078n = spannable;
    }

    private void a() {
        Spannable spannable = this.f1078n;
        if (!this.f1077m && c().a(spannable)) {
            this.f1078n = new SpannableString(spannable);
        }
        this.f1077m = true;
    }

    static b c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    Spannable b() {
        return this.f1078n;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i5) {
        return this.f1078n.charAt(i5);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.a(this.f1078n);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.b(this.f1078n);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f1078n.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f1078n.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f1078n.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i5, int i6, Class cls) {
        return this.f1078n.getSpans(i5, i6, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f1078n.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i5, int i6, Class cls) {
        return this.f1078n.nextSpanTransition(i5, i6, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        a();
        this.f1078n.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i5, int i6, int i7) {
        a();
        this.f1078n.setSpan(obj, i5, i6, i7);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i5, int i6) {
        return this.f1078n.subSequence(i5, i6);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f1078n.toString();
    }

    q(CharSequence charSequence) {
        this.f1078n = new SpannableString(charSequence);
    }
}
