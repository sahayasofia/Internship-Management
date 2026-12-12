/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {
      fontFamily: {
        sans: ['Outfit', '-apple-system', 'BlinkMacSystemFont', '"Segoe UI"', 'Roboto', 'Helvetica', 'Arial', 'sans-serif'],
      },
      // Readable type scale: every step is one notch larger than Tailwind's default.
      // 3xs / 2xs replace the old hard-coded 8–11px labels.
      fontSize: {
        '3xs': ['0.6875rem', { lineHeight: '1rem' }],      // 11px
        '2xs': ['0.75rem', { lineHeight: '1.125rem' }],    // 12px
        xs: ['0.8125rem', { lineHeight: '1.25rem' }],      // 13px (default 12px)
        sm: ['0.9375rem', { lineHeight: '1.5rem' }],       // 15px (default 14px)
        base: ['1rem', { lineHeight: '1.625rem' }],        // 16px
        lg: ['1.125rem', { lineHeight: '1.75rem' }],       // 18px
        xl: ['1.3125rem', { lineHeight: '1.875rem' }],     // 21px
        '2xl': ['1.625rem', { lineHeight: '2.125rem' }],   // 26px
        '3xl': ['2rem', { lineHeight: '2.5rem' }],         // 32px
      },
      // Softer, layered shadows for a cleaner, modern look
      boxShadow: {
        sm: '0 1px 2px 0 rgb(15 23 42 / 0.04), 0 1px 3px 0 rgb(15 23 42 / 0.05)',
        DEFAULT: '0 2px 4px -1px rgb(15 23 42 / 0.05), 0 4px 8px -2px rgb(15 23 42 / 0.06)',
        md: '0 4px 8px -2px rgb(15 23 42 / 0.06), 0 8px 16px -4px rgb(15 23 42 / 0.08)',
        lg: '0 12px 24px -6px rgb(15 23 42 / 0.10), 0 4px 8px -4px rgb(15 23 42 / 0.05)',
      },
      borderRadius: {
        lg: '0.625rem',   // 10px (default 8px)
        xl: '0.875rem',   // 14px (default 12px)
      },
    },
  },
  plugins: [],
}
